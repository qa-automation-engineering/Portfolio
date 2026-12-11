# Backend SDET — engineering portfolio

Backend quality engineering for REST APIs, event-driven microservices and distributed systems. I design Java test frameworks, automate integration and contract verification, and build my own engineering tools to reduce repetitive work and make results reproducible.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [HeadHunter résumé](https://hh.ru/resume/4ab050faff117af82e0039ed1f75694a414b50) · [Habr Career](https://career.habr.com/maksb777)

## Selected engineering projects

| Project | Engineering scope | Evidence |
|---|---|---|
| **[OrderFlow — Backend API Quality Platform](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform)** · [dashboard](https://qa-automation-engineering.github.io/OrderFlow-API-Quality-Platform/) | Java 21, Spring Boot, REST, gRPC, Kafka, PostgreSQL, Pact, Testcontainers. Five-service backend; transactional consistency, asynchronous flows, contracts and recovery. | [210 scenarios, 630/630 executions, 8/8 controlled defects detected](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) · [CI](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/actions/runs/48614143278) |
| **[QA TestForge](https://github.com/qa-automation-engineering/qa-testforge)** · [Windows release](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) | Local engineering tool that converts supported OpenAPI and Postman definitions into reviewable Java REST Assured tests with JUnit 5 or TestNG. | Published v0.2.2; import, planning, generation, compilation, execution and reporting in the documented scope. |
| **[API Access Control & Reliability Lab](https://github.com/qa-automation-engineering/api-access-control-reliability-lab)** | Java API integration tests, authorization, tenant isolation, concurrent operations and reliability on a synthetic service. | [30 JUnit methods, 16 schema checks, 4/4 controlled defects detected](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |
| **[Banking Performance Engineering Lab](https://github.com/qa-automation-engineering/banking-performance-engineering-lab)** | Java API performance, PostgreSQL query analysis, Gatling, JMeter and JVM diagnostics. | [Median p95: 23 → 10 ms](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json), three runs per version. |

## Technical focus

- **Backend automation:** Java 21, Spring Boot, REST Assured, JUnit 5, TestNG, Maven.
- **Distributed systems:** Kafka, PostgreSQL, gRPC, event consistency, idempotency, recovery and integration tests.
- **Test infrastructure:** Testcontainers, Docker, Pact, OpenAPI, CI/CD and reproducible evidence.
- **Advanced testing direction:** stateful model-based testing, property-based testing, jqwik and Toxiproxy; dedicated demonstrator is planned, not yet published.
- **Personal engineering tools:** automated test generation, synthetic data preparation, diagnostics and reporting. Python and Go support the tooling where appropriate.

## Open-source contributions

Submitted to the official TestNG project. Both pull requests were open and not merged as of 11 December 2026.

- [TestNG PR #3698](https://github.com/testng-team/testng/pull/3698) — reproducible large-suite performance benchmarks.
- [TestNG PR #3699](https://github.com/testng-team/testng/pull/3699) — XML suite round-trip regression fix and tests.

The laboratories use synthetic data and controlled environments. Evidence is dated and tied to tested revisions; these are portfolio projects, not claims of production deployment or customer contracts.
