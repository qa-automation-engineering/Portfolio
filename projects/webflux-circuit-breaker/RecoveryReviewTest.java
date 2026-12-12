package ai.jev.resilience;

import ai.jev.resilience.annotation.SemanticCircuitBreaker;
import ai.jev.resilience.detector.SemanticFailureDetector;
import ai.jev.resilience.detector.SemanticVerdict;
import ai.jev.resilience.exception.SemanticEvaluationException;
import ai.jev.resilience.exception.SemanticFailureException;
import ai.jev.resilience.spi.SemanticDetectorProvider;
import com.fasterxml.jackson.databind.JsonNode;
import io.github.resilience4j.circuitbreaker.*;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import okhttp3.mockwebserver.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.time.Duration;
import java.util.concurrent.atomic.*;
import static org.assertj.core.api.Assertions.assertThat;

class RecoveryReviewTest {
    static final Duration WAIT = Duration.ofSeconds(10);
    static final String OK = "{\"status\":\"APPROVED\"}";
    static final String DOWN = "{\"status\":\"MAINTENANCE\"}";
    @Configuration(proxyBeanMethods = false)
    @EnableAutoConfiguration
    static class App {}
    static class HttpClient {
        private final WebClient web;
        HttpClient(String baseUrl) { web = WebClient.builder().baseUrl(baseUrl).build(); }
        @SemanticCircuitBreaker
        @io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker(name = "payments")
        public Mono<String> fetch() {
            return web.get().uri("/payment").retrieve().bodyToMono(String.class);
        }
    }
    static MockResponse response(String body) {
        return new MockResponse().setResponseCode(200).setHeader("Content-Type","application/json").setBody(body);
    }

    @ParameterizedTest
    @CsvSource({"true,error","false,error","true,timeout","false,timeout"})
    void realHttpRecoveryWithUnavailableDetector(boolean failOpen, String outage) throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.start();
            AtomicBoolean offline = new AtomicBoolean();
            AtomicInteger evaluations = new AtomicInteger();
            SemanticDetectorProvider provider = new SemanticDetectorProvider() {
                public String id() { return "recovery-review"; }
                public SemanticFailureDetector create() {
                    return (body, context) -> {
                        evaluations.incrementAndGet();
                        if (offline.get()) return outage.equals("timeout") ? Mono.never()
                                : Mono.error(new IllegalStateException("detector offline"));
                        return Mono.just(SemanticVerdict.fromScore(body.contains("MAINTENANCE") ? 1 : 0));
                    };
                }
            };
            new ApplicationContextRunner().withUserConfiguration(App.class)
                    .withBean(SemanticDetectorProvider.class, () -> provider)
                    .withBean(HttpClient.class, () -> new HttpClient(server.url("/").toString()))
                    .withPropertyValues("resilience.semantic.provider=recovery-review",
                            "resilience.semantic.timeout=100ms",
                            "resilience.semantic.fail-open=" + failOpen,
                            "resilience4j.circuitbreaker.instances.payments.sliding-window-size=2",
                            "resilience4j.circuitbreaker.instances.payments.minimum-number-of-calls=2",
                            "resilience4j.circuitbreaker.instances.payments.failure-rate-threshold=50",
                            "resilience4j.circuitbreaker.instances.payments.permitted-number-of-calls-in-half-open-state=2",
                            "resilience4j.circuitbreaker.instances.payments.ignore-exceptions[0]=" + SemanticEvaluationException.class.getName())
                    .run(ctx -> {
                        assertThat(ctx).hasNotFailed();
                        HttpClient client = ctx.getBean(HttpClient.class);
                        CircuitBreaker cb = ctx.getBean(CircuitBreakerRegistry.class).circuitBreaker("payments");
                        AtomicInteger successes = new AtomicInteger();
                        AtomicInteger ignored = new AtomicInteger();
                        cb.getEventPublisher().onSuccess(e -> successes.incrementAndGet()).onIgnoredError(e -> ignored.incrementAndGet());
                        for (int i=0; i<2; i++) {
                            server.enqueue(response(DOWN));
                            StepVerifier.create(client.fetch()).expectError(SemanticFailureException.class).verify(WAIT);
                        }
                        assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.OPEN);
                        assertThat(server.getRequestCount()).isEqualTo(2);
                        StepVerifier.create(client.fetch()).expectError(CallNotPermittedException.class).verify(WAIT);
                        assertThat(server.getRequestCount()).isEqualTo(2);
                        cb.transitionToHalfOpenState(); // Wait scheduling is outside this test's scope.
                        offline.set(true);
                        for (int i=0; i<2; i++) {
                            server.enqueue(response(DOWN));
                            if (failOpen) StepVerifier.create(client.fetch()).expectNext(DOWN).expectComplete().verify(WAIT);
                            else StepVerifier.create(client.fetch()).expectError(SemanticEvaluationException.class).verify(WAIT);
                        }
                        assertThat(server.getRequestCount()).isEqualTo(4);
                        assertThat(evaluations.get()).isEqualTo(4);
                        assertThat(cb.getMetrics().getNumberOfFailedCalls()).isZero();
                        assertThat(cb.getState()).isEqualTo(failOpen ? CircuitBreaker.State.CLOSED : CircuitBreaker.State.HALF_OPEN);
                        assertThat(successes.get()).isEqualTo(failOpen ? 2 : 0);
                        assertThat(ignored.get()).isEqualTo(failOpen ? 0 : 2);
                        offline.set(false);
                        if (!failOpen) {
                            for (int i=0; i<2; i++) {
                                server.enqueue(response(DOWN));
                                StepVerifier.create(client.fetch()).expectError(SemanticFailureException.class).verify(WAIT);
                            }
                            assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.OPEN);
                            cb.transitionToHalfOpenState();
                        }
                        for (int i=0; i<2; i++) {
                            server.enqueue(response(OK));
                            StepVerifier.create(client.fetch()).expectNext(OK).expectComplete().verify(WAIT);
                        }
                        assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);
                    });
        }
    }

    @Test
    void contractClassifierOverRealHttpAndIgnoredBusinessProbe() throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.start();
            WebClient web = WebClient.create(server.url("/").toString());
            CircuitBreaker cb = IndependentReviewTest.breaker("socket-contract");
            String[] bodies = {OK, IndependentReviewTest.NOTE, IndependentReviewTest.LIMIT, IndependentReviewTest.DOWN};
            for (int i=0; i<bodies.length; i++) {
                server.enqueue(response(bodies[i]));
                Mono<JsonNode> call = web.get().uri("/payment").retrieve().bodyToMono(JsonNode.class)
                        .flatMap(IndependentReviewTest::classify).transformDeferred(CircuitBreakerOperator.of(cb));
                if (i<2) StepVerifier.create(call).expectNextMatches(n -> n.path("status").asText().equals("APPROVED")).expectComplete().verify(WAIT);
                else StepVerifier.create(call).expectError(i==2 ? IndependentReviewTest.BusinessDecline.class
                        : IndependentReviewTest.DependencyFailure.class).verify(WAIT);
            }
            assertThat(server.getRequestCount()).isEqualTo(4);
            assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.OPEN);
            cb.transitionToHalfOpenState();
            for (int i=0; i<4; i++) {
                server.enqueue(response(IndependentReviewTest.LIMIT));
                StepVerifier.create(web.get().uri("/payment").retrieve().bodyToMono(JsonNode.class)
                        .flatMap(IndependentReviewTest::classify).transformDeferred(CircuitBreakerOperator.of(cb)))
                        .expectError(IndependentReviewTest.BusinessDecline.class).verify(WAIT);
            }
            assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.HALF_OPEN);
            assertThat(cb.getMetrics().getNumberOfBufferedCalls()).isZero();
        }
    }

    @Test
    void businessDeclineAsDataCanProveAvailabilityBeforeDomainMapping() throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.start();
            WebClient web = WebClient.create(server.url("/").toString());
            CircuitBreaker cb = IndependentReviewTest.breaker("business-as-data");
            AtomicInteger successes = new AtomicInteger();
            cb.getEventPublisher().onSuccess(e -> successes.incrementAndGet());
            cb.transitionToOpenState();
            cb.transitionToHalfOpenState();
            for (int i=0; i<2; i++) {
                server.enqueue(response(IndependentReviewTest.LIMIT));
                Mono<JsonNode> call = web.get().uri("/payment").retrieve().bodyToMono(JsonNode.class)
                        .flatMap(body -> switch (body.path("status").asText()) {
                            case "APPROVED", "DECLINED" -> Mono.just(body);
                            case "MAINTENANCE" -> Mono.<JsonNode>error(new IndependentReviewTest.DependencyFailure());
                            default -> Mono.<JsonNode>error(new IllegalArgumentException("Unrecognized contract status"));
                        })
                        .transformDeferred(CircuitBreakerOperator.of(cb))
                        .flatMap(IndependentReviewTest::classify);
                StepVerifier.create(call).expectError(IndependentReviewTest.BusinessDecline.class).verify(WAIT);
            }
            assertThat(server.getRequestCount()).isEqualTo(2);
            assertThat(successes.get()).isEqualTo(2);
            assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);
        }
    }
}

