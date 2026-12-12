# Backend SDET — engineering portfolio

Java backend automation, distributed-system reliability and performance diagnosis. Each case below links an engineering problem to source code, reproducible execution and recorded results.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [Credential verification](Certificates/README.md) · [HeadHunter](https://hh.ru/resume/4ab050faff117af82e0039ed1f75694a414b50) · [Habr Career](https://career.habr.com/maksb777)

## Engineering tools and distributed systems

| Project | Problem and implementation | Results to inspect |
| --- | --- | --- |
| **[CausalQA](projects/causalqa.md)** | Compare two backend versions, check business invariants and reduce a reproducible failing workflow. Java 21, Spring Boot, React, SQL/Kafka/gRPC observations. | [Release 1.0.0](https://github.com/qa-automation-engineering/CausalQA/releases/tag/v1.0.0) · [641 Maven tests; seven accepted workflows](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| **[QA IncidentLab](projects/incidentlab.md)** | Reproduce concurrent transaction failures and infrastructure faults in Java services with PostgreSQL, Kafka and Toxiproxy. | [32 real distributed experiments; four controlled defects; six invariants](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) |
| **[OrderFlow](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform)** | Verify an order lifecycle across five Spring Boot services: contracts, events, idempotency, compensation and recovery. | [210 scenarios, 630 executions across three runs, eight controlled defects](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) |
| **[LoadTrace QA](projects/loadtrace-qa.md)** | Execute k6 workloads, correlate latency/error charts, compare versions and apply performance budgets in CI. Go, React, SQLite. | [Interactive recorded demo](https://qa-automation-engineering.github.io/loadtrace-qa/) · [Published release](https://github.com/qa-automation-engineering/loadtrace-qa/releases/latest) |
| **[QA TestForge](projects/testforge.md)** | Generate Java REST Assured contract tests from supported OpenAPI/Postman definitions with JUnit 5 or TestNG. Local Go application. | [Windows release 0.2.2](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) · [Architecture](https://github.com/qa-automation-engineering/qa-testforge/blob/main/docs/ARCHITECTURE.md) |

## Focused testing cases

| Case | Engineering task | Recorded result |
| --- | --- | --- |
| **[Banking Performance Lab](projects/banking-performance.md)** | Diagnose a PostgreSQL bottleneck with Gatling/JMeter and JVM measurements; compare a composite index under the same workload. | [Median p95: 23 → 10 ms; three runs per version](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json) |
| **[Banking E2E Automation](projects/banking-e2e.md)** | Verify a mortgage application through API, browser, database and BDD suites. Java 21, Selenium/Selenide, TestNG, REST Assured, PostgreSQL. | [122 unique cases; 244 Chrome/Edge executions](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/evidence/ci/hosted-verification.json) |
| **[API Access Control & Reliability](projects/api-access-control.md)** | Check API-key lifecycle, tenant isolation, concurrent quotas and database-failure behavior. | [30 JUnit methods, 16 response-schema checks, four controlled defects](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |

## Implementation responsibilities

| Language | Role |
| --- | --- |
| Java 21 | Backend services, domain models, primary API/UI/integration tests and the CausalQA engine |
| Go | Portable QA TestForge and LoadTrace applications |
| Python | Experiment orchestration, synthetic data, independent evidence processing and release checks |
| TypeScript / React | Browser workspaces and diagnostic dashboards |
| SQL | Database assertions, projections, query analysis and optimization |

## Open-source contributions

- [TestNG #3698](https://github.com/testng-team/testng/pull/3698): reproducible large-suite performance benchmarks — open.
- [TestNG #3699](https://github.com/testng-team/testng/pull/3699): preserve CLI selection across suite XML serialization — open.

Reports identify the source revision, workload and environment used. Measurements describe controlled test labs with synthetic data.
