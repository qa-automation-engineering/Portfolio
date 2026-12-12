# When HTTP 200 counts as a failure in WebFlux and Resilience4j

A payment API returns HTTP 200 during maintenance. The caller sees the same exception in both experiments below, but the order of the Reactor operators determines what the circuit breaker records.

[Русский](README_RU.md) · [Published answer in Spring Office Hours](https://github.com/spring-office-hours/www/discussions/6#discussioncomment-20335991)

| Where the client checks the response body | What the caller sees | What the breaker records |
| --- | --- | --- |
| Before `CircuitBreakerOperator` | `Maintenance` | One failed call |
| After `CircuitBreakerOperator` | `Maintenance` | One successful call |

Keep the vendor’s response mapping next to the WebClient decoder. In this example a documented `LIMIT_EXCEEDED` decline passes through the availability breaker as a valid response. The caller still receives the decline. Endpoints that share the same vendor contract can reuse the classifier. [Payment boundary test](PaymentBoundaryTest.java) · [Upstream payment example](https://github.com/Vicente-MD/jev-resilience/pull/7)

**Recovery probes.** In a separate experiment the payment service kept returning maintenance responses while the detector was unavailable. With two permitted `HALF_OPEN` probes, fail-open passed both replies through and the breaker closed. With fail-open disabled and `SemanticEvaluationException` excluded from the failure statistics, the breaker stayed `HALF_OPEN` after both probes. The test enters `HALF_OPEN` explicitly. [Recovery test](RecoveryReviewTest.java) · [Supporting tests and fixtures](IndependentReviewTest.java)

## Reproduce the checks

Use JDK 21, Maven and Git Bash or a POSIX shell. Start in an empty directory. The tests use local responses and require no API key. The checkout below pins [Semantic Resilience 0.2.0](https://github.com/Vicente-MD/jev-resilience/tree/154ecc1ee456aab7320d45ed403722a0da8a4625).

```bash
git clone --depth 1 https://github.com/qa-automation-engineering/Portfolio.git
git clone https://github.com/Vicente-MD/jev-resilience.git
cd jev-resilience
git checkout --detach 154ecc1ee456aab7320d45ed403722a0da8a4625
cp ../Portfolio/projects/webflux-circuit-breaker/*Test.java src/test/java/ai/jev/resilience/
mvn -B -Dtest=PaymentBoundaryTest test
mvn -B -Dtest=IndependentReviewTest,RecoveryReviewTest test
```

The recorded clean suite passed 61 tests (51 upstream and 10 added). A separate checkout passed all 3 payment boundary tests. [Maven results from both runs](RUNS.txt) · [Answer with the full Java example](DISCUSSION_REPLY_EN.md)
