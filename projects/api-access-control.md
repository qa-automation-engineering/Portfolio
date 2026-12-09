# API Access Control & Reliability Lab

[Source](https://github.com/qa-automation-engineering/api-access-control-reliability-lab) · [Run instructions](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/REPRODUCIBILITY.md) · [Report](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/reports/index.html) · [Release](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/releases/tag/v1.0.0)

## Problem and implementation

Verify that API keys, tenant boundaries and rate limits continue to behave correctly during concurrent access and database outages. The project implements an owned synthetic Java/PostgreSQL service and checks it with JUnit, REST Assured, schema checks, controlled mutations and JMeter. Python scripts support local reproduction and contract/integration checks.

## Result

**30 JUnit methods passed, 16 response-schema checks, 4/4 controlled defects detected**, and 4,300 measured HTTP requests with no unexpected responses. The quota-boundary run intentionally includes 93 HTTP 429 responses. [Evidence index](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/blob/main/docs/EVIDENCE_INDEX.md) · [Successful CI](https://github.com/qa-automation-engineering/api-access-control-reliability-lab/actions).

The study uses a single JVM and local PostgreSQL. Quotas are not distributed or persistent across restarts. This is an independent portfolio case inspired by a published order, not a customer contract.
