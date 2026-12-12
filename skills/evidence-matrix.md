# Skills mapped to source and evidence

| Competency | Published implementation | Review |
| --- | --- | --- |
| Backend regression analysis | CausalQA: typed workflows, exact semantic comparison, independent business invariants and fresh-replay minimization | [Architecture and source](https://github.com/qa-automation-engineering/CausalQA) · [Release verification](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| Java test-framework architecture | OrderFlow: five Spring Boot services, Java automation framework and integration suites | [Test architecture](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/test-architecture.md) |
| REST, gRPC and asynchronous workflows | OrderFlow and CausalQA: HTTP, Kafka, PostgreSQL and unary gRPC observations | [OrderFlow results](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) · [CausalQA workflows](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/workflows.md) |
| Contract and integration testing | OpenAPI, Pact provider verification and Testcontainers in OrderFlow | [Source and results](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform) |
| Concurrency and fault injection | QA IncidentLab: two Java services, PostgreSQL/Kafka, Toxiproxy and six independently verified invariants | [Release report](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) |
| API authorization and isolation | API-key lifecycle, tenant boundaries, concurrency and bounded quotas | [Access-control evidence](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |
| Browser and end-to-end automation | Banking E2E: Selenium/Selenide, TestNG, API, database and BDD suites | [122 unique cases, Chrome/Edge execution](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/evidence/ci/hosted-verification.json) |
| Performance diagnosis | Banking Performance Lab: SQL index comparison and JVM analysis; LoadTrace: k6, diagnostics and CI budgets | [SQL results](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json) · [LoadTrace validation](https://github.com/qa-automation-engineering/loadtrace-qa/blob/main/docs/validation.md) |
| Engineering-tool development | QA TestForge: local Go generator producing Java REST Assured contract tests | [Published application](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) |
| CI and distribution | CausalQA: source-bound hosted acceptance, Windows/Linux installation, real browser and container | [Executed gates](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md) |
| Open-source contributions | Two submitted TestNG changes: large-suite benchmarks and CLI-selection XML round-trip preservation | [PR #3698](https://github.com/testng-team/testng/pull/3698) · [PR #3699](https://github.com/testng-team/testng/pull/3699) — both open |

Measurements describe their recorded source revisions and controlled test environments. [Verified credential](../Certificates/README.md).
