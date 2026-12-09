# QA Automation & Performance Portfolio

API and browser automation, reproducible load experiments, database diagnostics and reliability checks.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [Certificate](Certificates/README.md)

## Open-source contributions — TestNG

Submitted to the official [TestNG repository](https://github.com/testng-team/testng). Both PRs were open and not merged when checked on 9 December 2026; follow the linked pages for review and CI status.

| Upstream work | Scope and evidence |
|---|---|
| [PR #3698 — Large-suite performance benchmarks](https://github.com/testng-team/testng/pull/3698) | Java workloads from 100 to 100,000 invocations, three workload types, 36 measured samples; timing, memory, report sizes and reproducible baseline. |
| [PR #3699 — XML suite round-trip regression](https://github.com/testng-team/testng/pull/3699) | Reproduced duplicate execution, implemented a focused fix and added regression tests; 16 targeted tests passed locally. |

## Load testing and diagnostics

| Project | Focus | Verified result |
|---|---|---|
| **[LoadTrace QA](projects/loadtrace-qa.md)** · [demo](https://qa-automation-engineering.github.io/loadtrace-qa/) | Go service and TypeScript/React dashboard for load experiments, live reports, CI thresholds and LLM evaluation | Built-in SQLite case: p99 **3,001 → 122 ms** |
| **[Banking Performance Lab](projects/banking-performance.md)** | Java/Spring Boot, Gatling Java DSL, JMeter; Python orchestration, data generation and analysis; SQL/JVM diagnostics | Three runs per version: median p95 **23 → 10 ms**; 30-minute soak |

## API and browser automation

| Project | Focus | Verified result |
|---|---|---|
| **[Banking E2E Automation](projects/banking-e2e.md)** | Java application and UI/API/DB/BDD tests; Python orchestration, dashboard and reporting | **122 unique cases / 244 hosted executions** |
| **[API Access Control & Reliability Lab](projects/api-access-control.md)** | Java/Spring Boot, JUnit, REST Assured and JMeter; Python reproduction/check scripts | **30 JUnit methods, 16 schema checks, 4/4 controlled defects detected** |
| **[Avito API Automation](projects/avito-api.md)** | Java REST Assured/JUnit API tests; Python runner, evidence processing and runner checks | **16 scenarios / 40 executions** per full API run |

**Languages by responsibility:** Java 21 — test services and primary automation; Python — orchestration, data, reporting and supporting automated checks; Go — LoadTrace QA service; TypeScript/React — its dashboard. GitHub language labels can reflect the larger Python tooling layer in Java-based labs.

Select a project to see its source, run instructions, measurements and limits. The labs use synthetic data; the Avito work is an independent response to a public assignment.

