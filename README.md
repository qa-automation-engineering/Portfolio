# Backend SDET — engineering portfolio

Backend quality engineering for REST APIs, event-driven microservices and distributed systems. I design Java test frameworks, automate integration and contract verification, and build my own engineering tools to reduce repetitive work and make results reproducible.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [HeadHunter résumé](https://hh.ru/resume/4ab050faff117af82e0039ed1f75694a414b50) · [Habr Career](https://career.habr.com/maksb777)

## Selected engineering projects

| Project | Engineering scope | Evidence |
|---|---|---|
| **[CausalQA — regression intelligence](https://github.com/qa-automation-engineering/CausalQA)** | Java 21 / Spring Boot, React/TypeScript. Baseline/candidate workflows, HTTP/gRPC/SQL/Kafka observations, business invariants, verified evidence and fresh-replay minimization. | [v1.0.0](https://github.com/qa-automation-engineering/CausalQA/releases/tag/v1.0.0) · [641 Maven tests; 7 accepted hosted gates; Windows/Linux/container installation](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| **[QA IncidentLab — Distributed Systems Reliability Lab](https://github.com/qa-automation-engineering/qa-incidentlab)** | Java 21 / Spring Boot, PostgreSQL, Kafka, Testcontainers, Toxiproxy. Controlled failures, concurrent transactions, six independent invariants and raw-evidence verification. | [v1.0.0](https://github.com/qa-automation-engineering/qa-incidentlab/releases/tag/v1.0.0) · [32 real distributed experiments, 4/4 controlled defects](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) · [CI](https://github.com/qa-automation-engineering/qa-incidentlab/actions/runs/48795711017) |
| **[OrderFlow — Backend API Quality Platform](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform)** · [dashboard](https://qa-automation-engineering.github.io/OrderFlow-API-Quality-Platform/) | Java 21, Spring Boot, REST, gRPC, Kafka, PostgreSQL, Pact, Testcontainers. Five-service backend; transactional consistency, asynchronous flows, contracts and recovery. | [210 scenarios, 630/630 executions, 8/8 controlled defects detected](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) · [CI](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/actions/runs/48614143278) |
| **[QA TestForge](https://github.com/qa-automation-engineering/qa-testforge)** · [Windows release](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) | Local engineering tool that converts supported OpenAPI and Postman definitions into reviewable Java REST Assured tests with JUnit 5 or TestNG. | Published v0.2.2; import, planning, generation, compilation, execution and reporting in the documented scope. |
| **[API Access Control & Reliability Lab](https://github.com/qa-automation-engineering/api-access-control-reliability-lab)** | Java API integration tests, authorization, tenant isolation, concurrent operations and reliability on a synthetic service. | [30 JUnit methods, 16 schema checks, 4/4 controlled defects detected](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |
| **[Banking Performance Engineering Lab](https://github.com/qa-automation-engineering/banking-performance-engineering-lab)** | Java API performance, PostgreSQL query analysis, Gatling, JMeter and JVM diagnostics. | [Median p95: 23 → 10 ms](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json), three runs per version. |

## Why these languages

| Project | Implementation and language choice |
|---|---|
| **QA IncidentLab** | **Java 21** implements the services, experimental runner and invariant checker; **Python** independently recalculates verdicts from raw observations. Toxiproxy, Testcontainers, Kafka and PostgreSQL support isolated experiments. |
| **OrderFlow** | **Java 21** implements the backend, domain model and test framework: static typing and a single JVM ecosystem make business invariants, service contracts and integration tests easier to maintain together. **Python** handles evidence processing and quality gates; it is not the primary test language. |
| **QA TestForge** | **Go** implements the local CLI, parser, generator and embedded web server so the tool can be delivered as a standalone Windows executable without requiring a JVM just to generate tests. **Java 21** is the generated test language (REST Assured, JUnit 5/TestNG); a JDK and Maven are needed to compile and run those tests. HTML/CSS/JavaScript implement the local interface. |
| **API Access Control & Reliability Lab** | **Java 21 / Spring Boot** implements the synthetic API and its primary JUnit/REST Assured integration tests, keeping business logic and assertions in the same ecosystem. **Python** supports reproduction, additional checks and evidence processing. **JMeter** is used for controlled load experiments. |
| **Banking Performance Lab** | **Java 21** implements the API and Gatling Java DSL scenarios, which allows investigation of JVM and PostgreSQL performance. **Python** coordinates data generation, process execution, monitoring and analysis; it complements rather than replaces Java test code. **SQL** is used to inspect and optimize database queries. |

GitHub's language badge reflects detected source volume, not the role of a language. Python can therefore be the displayed language of a Java-based laboratory with substantial automation tooling; Go is correctly displayed for the QA TestForge executable. The choices above describe actual project responsibilities, not a claim that every repository is written entirely in Java.

## Technical focus

- **Backend automation:** Java 21, Spring Boot, REST Assured, JUnit 5, TestNG, Maven.
- **Distributed systems:** Kafka, PostgreSQL, gRPC, event consistency, idempotency, recovery and integration tests.
- **Test infrastructure:** Testcontainers, Docker, Pact, OpenAPI, CI/CD and reproducible evidence.
- **Advanced testing direction:** Toxiproxy and transactional invariant checks are demonstrated in QA IncidentLab. Stateful model-based testing, property-based testing and jqwik remain a separate planned demonstrator.
- **Personal engineering tools:** automated test generation, synthetic data preparation, diagnostics and reporting. Python and Go support the tooling where appropriate.

## Open-source contributions

Submitted to the official TestNG project. Both pull requests were open and not merged as of 11 December 2026.

- [TestNG PR #3698](https://github.com/testng-team/testng/pull/3698) — reproducible large-suite performance benchmarks.
- [TestNG PR #3699](https://github.com/testng-team/testng/pull/3699) — XML suite round-trip regression fix and tests.

The laboratories use synthetic data and controlled environments. Evidence is dated and tied to tested revisions; these are portfolio projects, not claims of production deployment or customer contracts.
