package ai.jev.resilience;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentBoundaryTest {
    private static final Duration WAIT = Duration.ofSeconds(10);
    private static final String SETTLED = "{\"status\":\"settled\"}";
    private static final String LIMIT = "{\"status\":\"declined\",\"code\":\"LIMIT_EXCEEDED\"}";
    private static final String MAINTENANCE =
            "{\"status\":\"error\",\"message\":\"Payment system under maintenance\"}";
    private static final String HEALTHY_NOTE =
            "{\"status\":\"settled\",\"note\":\"Payment system under maintenance yesterday\"}";

    static final class Maintenance extends RuntimeException {}
    static final class UnrecognizedResponse extends RuntimeException {}

    // Mapping for the demo fixtures. An unrecognized reply is surfaced explicitly.
    static Mono<JsonNode> classify(JsonNode reply) {
        String status = reply.path("status").asText();
        if (status.equals("error") &&
                reply.path("message").asText().equals("Payment system under maintenance")) {
            return Mono.error(new Maintenance());
        }
        if (status.equals("settled") ||
                (status.equals("declined") && reply.path("code").asText().equals("LIMIT_EXCEEDED"))) {
            return Mono.just(reply);
        }
        return Mono.error(new UnrecognizedResponse());
    }

    private static Mono<JsonNode> read(WebClient web) {
        return web.get().uri("/payment").retrieve().bodyToMono(JsonNode.class)
                .switchIfEmpty(Mono.error(new UnrecognizedResponse()));
    }

    static Mono<JsonNode> payment(WebClient web, CircuitBreaker breaker) {
        return read(web).flatMap(PaymentBoundaryTest::classify)
                .transformDeferred(CircuitBreakerOperator.of(breaker));
    }

    private static CircuitBreaker breaker() {
        return CircuitBreaker.of("payments", CircuitBreakerConfig.custom()
                .slidingWindowSize(8).minimumNumberOfCalls(8)
                .ignoreExceptions(UnrecognizedResponse.class).build());
    }

    private static void enqueue(MockWebServer stub, String body) {
        stub.enqueue(new MockResponse().setResponseCode(200)
                .setHeader("Content-Type", "application/json").setBody(body));
    }

    @Test
    void countsMaintenanceAndPreservesTheVendorsBusinessReply() throws Exception {
        try (MockWebServer stub = new MockWebServer()) {
            stub.start();
            WebClient web = WebClient.create(stub.url("/").toString());
            CircuitBreaker cb = breaker();
            for (String body : new String[]{SETTLED, HEALTHY_NOTE, LIMIT, MAINTENANCE}) {
                enqueue(stub, body);
            }
            StepVerifier.create(payment(web, cb)).expectNextMatches(v -> "settled".equals(v.path("status").asText()))
                    .expectComplete().verify(WAIT);
            StepVerifier.create(payment(web, cb)).expectNextMatches(v -> "settled".equals(v.path("status").asText()))
                    .expectComplete().verify(WAIT);
            StepVerifier.create(payment(web, cb)).expectNextMatches(v -> "LIMIT_EXCEEDED".equals(v.path("code").asText()))
                    .expectComplete().verify(WAIT);
            StepVerifier.create(payment(web, cb)).expectError(Maintenance.class).verify(WAIT);
            assertEquals(4, stub.getRequestCount());
            assertEquals(3, cb.getMetrics().getNumberOfSuccessfulCalls());
            assertEquals(1, cb.getMetrics().getNumberOfFailedCalls());
        }
    }

    @Test
    void classificationOutsideTheBreakerRecordsMaintenanceAsSuccess() throws Exception {
        try (MockWebServer stub = new MockWebServer()) {
            stub.start();
            WebClient web = WebClient.create(stub.url("/").toString());
            CircuitBreaker cb = breaker();
            enqueue(stub, MAINTENANCE);
            StepVerifier.create(read(web).transformDeferred(CircuitBreakerOperator.of(cb))
                            .flatMap(PaymentBoundaryTest::classify))
                    .expectError(Maintenance.class).verify(WAIT);
            assertEquals(1, cb.getMetrics().getNumberOfSuccessfulCalls());
            assertEquals(0, cb.getMetrics().getNumberOfFailedCalls());
        }
    }

    @Test
    void unknownOrEmptyReplyIsSurfacedWithoutProvidingEvidenceOfRecovery() throws Exception {
        try (MockWebServer stub = new MockWebServer()) {
            stub.start();
            WebClient web = WebClient.create(stub.url("/").toString());
            CircuitBreaker cb = breaker();
            for (String body : new String[]{"{\"status\":\"unexpected\"}", ""}) {
                enqueue(stub, body);
                StepVerifier.create(payment(web, cb)).expectError(UnrecognizedResponse.class).verify(WAIT);
            }
            assertEquals(2, stub.getRequestCount());
            assertEquals(0, cb.getMetrics().getNumberOfBufferedCalls());
        }
    }
}
