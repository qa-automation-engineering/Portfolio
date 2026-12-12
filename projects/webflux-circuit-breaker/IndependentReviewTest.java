package ai.jev.resilience;
import ai.jev.resilience.annotation.SemanticCircuitBreaker;
import ai.jev.resilience.detector.SemanticFailureDetector;
import ai.jev.resilience.exception.*;
import com.fasterxml.jackson.databind.*;
import io.github.resilience4j.circuitbreaker.*;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.web.reactive.function.client.*;
import org.springframework.http.*;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.time.Duration;
import static org.assertj.core.api.Assertions.*;
class IndependentReviewTest {
  static final Duration WAIT=Duration.ofSeconds(5);
  static final ObjectMapper JSON=new ObjectMapper();
  static final String OK="{\"status\":\"APPROVED\",\"message\":\"No incidents\"}";
  static final String NOTE="{\"status\":\"APPROVED\",\"message\":\"Service is not under maintenance\"}";
  static final String LIMIT="{\"status\":\"DECLINED\",\"error\":\"customer limit exceeded\"}";
  static final String DOWN="{\"status\":\"MAINTENANCE\",\"message\":\"System under maintenance\"}";
  static class DependencyFailure extends RuntimeException {}
  static class BusinessDecline extends RuntimeException {}
  static Mono<JsonNode> classify(JsonNode body) {
    return switch(body.path("status").asText()) {
      case "APPROVED" -> Mono.just(body);
      case "DECLINED" -> Mono.error(new BusinessDecline());
      case "MAINTENANCE" -> Mono.error(new DependencyFailure());
      default -> Mono.error(new IllegalArgumentException("Unrecognized contract status"));
    };
  }
  static CircuitBreaker breaker(String name) {
    return CircuitBreaker.of(name,CircuitBreakerConfig.custom()
      .slidingWindowSize(2).minimumNumberOfCalls(2).failureRateThreshold(50)
      .permittedNumberOfCallsInHalfOpenState(2)
      .ignoreExceptions(BusinessDecline.class,SemanticEvaluationException.class)
      .build());
  }
  static Mono<JsonNode> client(String body,CircuitBreaker cb,boolean correctOrder) {
    WebClient web=WebClient.builder().exchangeFunction(r -> Mono.just(
      ClientResponse.create(HttpStatus.OK).header("Content-Type","application/json").body(body).build())).build();
    Mono<JsonNode> decoded=web.get().uri("http://local.invalid/payment").retrieve().bodyToMono(JsonNode.class);
    return correctOrder ? decoded.flatMap(IndependentReviewTest::classify).transformDeferred(CircuitBreakerOperator.of(cb))
      : decoded.transformDeferred(CircuitBreakerOperator.of(cb)).flatMap(IndependentReviewTest::classify);
  }
  @Test void contractAwareWebClientDistinguishesFourCases() {
    var cb=breaker("contract");
    StepVerifier.create(client(OK,cb,true)).expectNextCount(1).expectComplete().verify(WAIT);
    StepVerifier.create(client(NOTE,cb,true)).expectNextCount(1).expectComplete().verify(WAIT);
    StepVerifier.create(client(LIMIT,cb,true)).expectError(BusinessDecline.class).verify(WAIT);
    assertThat(cb.getMetrics().getNumberOfFailedCalls()).isZero();
    StepVerifier.create(client(DOWN,cb,true)).expectError(DependencyFailure.class).verify(WAIT);
    assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.OPEN);
    cb.transitionToHalfOpenState();
    for(int i=0;i<2;i++) StepVerifier.create(client(OK,cb,true)).expectNextCount(1).expectComplete().verify(WAIT);
    assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);
  }
  @Test void wrongOperatorOrderHidesFailureFromBreaker() {
    var cb=breaker("wrong");
    for(int i=0;i<2;i++) StepVerifier.create(client(DOWN,cb,false)).expectError(DependencyFailure.class).verify(WAIT);
    assertThat(cb.getMetrics().getNumberOfFailedCalls()).isZero();
    assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);
  }
  ApplicationContextRunner runner() {
    return new ApplicationContextRunner().withUserConfiguration(RegressionTest.App.class);
  }
  @Test void heuristicFlagsHealthyNegationAndBusinessDecline() {
    runner().withPropertyValues("resilience.semantic.provider=heuristic").run(ctx -> {
      var service=ctx.getBean(RegressionTest.Service.class);
      for(String body:new String[]{NOTE,LIMIT})
        StepVerifier.create(service.fetch(body)).expectError(SemanticFailureException.class).verify(WAIT);
    });
  }
  @Test void defaultFailOpenCanCloseHalfOpenBreakerWithoutAnySuccessfulScreening() {
    var evaluations=new java.util.concurrent.atomic.AtomicInteger();
    runner().withBean(ai.jev.resilience.spi.SemanticDetectorProvider.class, () -> new ai.jev.resilience.spi.SemanticDetectorProvider() {
      public String id() { return "offline-review"; }
      public SemanticFailureDetector create() { return (body,context) -> { evaluations.incrementAndGet(); return Mono.error(new IllegalStateException("detector offline")); }; }
    })
      .withPropertyValues("resilience.semantic.provider=offline-review", "resilience.semantic.fail-open=true",
        "resilience4j.circuitbreaker.instances.payments.sliding-window-size=2",
        "resilience4j.circuitbreaker.instances.payments.minimum-number-of-calls=2",
        "resilience4j.circuitbreaker.instances.payments.permitted-number-of-calls-in-half-open-state=2")
      .run(ctx -> {
        var cb=ctx.getBean(CircuitBreakerRegistry.class).circuitBreaker("payments");
        cb.transitionToOpenState(); cb.transitionToHalfOpenState();
        for(int i=0;i<2;i++) StepVerifier.create(ctx.getBean(RegressionTest.Service.class).guarded(DOWN))
          .expectNext(DOWN).expectComplete().verify(WAIT);
        assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);
        assertThat(cb.getMetrics().getNumberOfFailedCalls()).isZero();
        assertThat(evaluations.get()).isEqualTo(2);
      });
  }
}

