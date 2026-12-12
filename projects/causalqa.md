# CausalQA — backend version comparison

[Source](https://github.com/qa-automation-engineering/CausalQA) · [Release 1.0.0](https://github.com/qa-automation-engineering/CausalQA/releases/tag/v1.0.0) · [Workflow guide](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/workflows.md) · [Verification](https://github.com/qa-automation-engineering/CausalQA/blob/main/docs/verification-1.0.0.md)

## Engineering problem

A successful API response can conceal an incorrect refund, a missing event or an invalid entitlement. Compare the same workflow on two backend versions and retain the evidence needed to reproduce a regression.

## Implementation

Java 21 engine in sixteen modules; Spring Boot server; React/TypeScript workspace; SQLite results catalog. Typed observations include HTTP, unary protobuf gRPC, approved read-only PostgreSQL projections, bounded Kafka snapshots and explicit Jaeger observations.

The engine compares exact values under a declared policy, checks independent business invariants, identifies the first observed divergent dependency frontier, and reduces a failing scenario while preserving its prerequisites. A separate fresh replay confirms the retained regression. The CLI provides a release decision and exports HTML, JSON, CSV and JUnit XML.

## Recorded result

- 641 Maven tests with no failures, errors or skips.
- 597 checks in each of three independent full regression runs.
- Seven accepted hosted workflows, including real integrations and Chromium.
- Windows, two Linux installations and a real Linux container.
- Core coverage: 96.49% lines / 78.84% branches across eight declared algorithmic modules.

Suites have different scopes. Whole-application coverage and exact source revisions are published in the verification report. Native execution uses explicitly configured local test labs.
