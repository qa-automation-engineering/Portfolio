Vicente, for the payment example I’d put the check in the vendor client, immediately after decoding the body. Have it emit an error for the vendor’s maintenance response, and let the availability breaker wrap that operation. I’d keep a documented `LIMIT_EXCEEDED` decline as a normal result: the caller still gets the decline, and the dependency has given a valid answer. If your application exposes a decline as a domain exception, you can do that conversion after the breaker.

```java
return read(web).flatMap(PaymentBoundaryTest::classify)
        .transformDeferred(CircuitBreakerOperator.of(breaker));
```

I tried both operator orders on 0.2.0 with a loopback HTTP server and the maintenance JSON from [your payment example](https://github.com/Vicente-MD/jev-resilience/pull/7). With the classifier inside the breaker, the caller saw `Maintenance` and Resilience4j recorded **one failure**. With the classifier after the breaker, the caller saw the same exception and Resilience4j recorded **one success**. That’s why I’d assert the breaker counters as well as the caller’s exception.

I’d extract the classifier when a second endpoint shares the same response contract. Each client can then call it at the same point after decoding. If several integrations need common timeout, fallback and reporting rules but use different response formats, I’d share those rules and keep a classifier for each vendor.

One detail I’d add to the [unscreened-response checklist](https://github.com/Vicente-MD/jev-resilience/issues/9) is what a recovery probe means. With two permitted HALF_OPEN calls, I saw two maintenance bodies pass through and close the breaker when the detector timed out under fail-open. With fail-open disabled and `SemanticEvaluationException` ignored as documented, the same two calls left it HALF_OPEN. For this integration I’d keep the known maintenance response deterministic so its classification stays available during a detector outage.

<details>
<summary>Reproduce the operator-order comparison on Java 21</summary>

Check out [0.2.0 at 154ecc1](https://github.com/Vicente-MD/jev-resilience/tree/154ecc1ee456aab7320d45ed403722a0da8a4625). Save the class below as `src/test/java/ai/jev/resilience/PaymentBoundaryTest.java`. From the repository root run `mvn -B -Dtest=PaymentBoundaryTest test`. All three tests passed. The mapping below covers the demo fixtures. For an unknown status or empty body this example raises an explicit error and excludes it from the breaker statistics.

```java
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
```

</details>
