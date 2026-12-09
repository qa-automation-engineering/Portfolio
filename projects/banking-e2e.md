# Banking E2E Automation

[Source](https://github.com/qa-automation-engineering/banking-e2e-automation) · [Architecture](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/docs/ARCHITECTURE.md) · [Test plan](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/docs/TEST_PLAN.md) · [Hosted CI](https://github.com/qa-automation-engineering/banking-e2e-automation/actions/runs/47761780674)

## Problem and implementation

Verify a mortgage application from payment calculation and draft creation through document upload, submission and a specialist decision.

Java 21 / Spring Boot / PostgreSQL; Selenium, Selenide, TestNG, JUnit 5, REST Assured, JDBC, Cucumber and WireMock. Python implements lab orchestration, the local dashboard, reporting and supporting checks. Java implements the application and primary test suites. Checks cover roles, record ownership, optimistic versions, transactions and audit history.

## Results

122 unique cases: 30 domain/config/security, 36 API, 15 DB/integration, 25 product UI, 6 panel UI and 10 BDD. Hosted Chrome and Edge jobs produced 244 executions with no failures, errors or skips.

Additional evidence includes six controlled mutations, independent dataset validation and a native Selenium Grid smoke. Browser repetitions are not counted as new scenarios.

[Evidence index](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/EVIDENCE_INDEX.md) · [Artifact verification](https://github.com/qa-automation-engineering/banking-e2e-automation/blob/main/evidence/ci/hosted-verification.json)

Tests use synthetic data. Docker runtime execution and the remaining dependency findings are documented in the source repository.
