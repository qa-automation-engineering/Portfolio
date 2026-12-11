# Skills and evidence

This matrix distinguishes published engineering evidence from future demonstration work.

| Competency | Published implementation | Evidence |
|---|---|---|
| Java backend test architecture | OrderFlow: five Spring Boot services, Java automation framework and integration suites | [Architecture](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/test-architecture.md) |
| REST API and distributed systems | REST Assured, Kafka, gRPC, PostgreSQL; idempotency, recovery and consistency | [OrderFlow](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform) |
| Integration and contract verification | Testcontainers, OpenAPI, Pact provider verification | [OrderFlow results](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/blob/main/docs/evidence/results.json) |
| Personal engineering automation | QA TestForge: local generation of Java starter contract tests from API definitions | [Release v0.2.2](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) |
| Reliability and access control | Controlled synthetic service and documented regression checks | [Evidence](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) |
| Performance diagnosis | Reproducible SQL optimization comparison and JVM analysis | [Results](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json) |
| CI/CD and reproducibility | Hosted full regression, dated results and source provenance | [OrderFlow CI](https://github.com/qa-automation-engineering/OrderFlow-API-Quality-Platform/actions/runs/48614143278) |
| Open source | TestNG upstream contributions (open, not merged as of 11 December 2026) | [PR #3698](https://github.com/testng-team/testng/pull/3698), [PR #3699](https://github.com/testng-team/testng/pull/3699) |
| Controlled fault injection, transactional invariants and concurrency | QA IncidentLab: two Java services, real PostgreSQL/Kafka, Toxiproxy, independent Python evidence verification | [v1.0.0](https://github.com/qa-automation-engineering/qa-incidentlab/releases/tag/v1.0.0) · [Acceptance](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md) |
| Stateful model-based / property-based testing, jqwik | Separate demonstrator planned; no published implementation claimed here | Pending publication |

All project measurements refer to controlled laboratory environments and recorded source revisions.
