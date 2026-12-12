# QA IncidentLab — distributed-system reliability

[Source](https://github.com/qa-automation-engineering/qa-incidentlab) · [Release 1.0.0](https://github.com/qa-automation-engineering/qa-incidentlab/releases/tag/v1.0.0) · [Acceptance report](https://github.com/qa-automation-engineering/qa-incidentlab/blob/v1.0.0/docs/REPORT.md)

## Engineering problem

Reproduce concurrent transaction errors and infrastructure failures while checking that business state remains consistent across services.

## Implementation

Two Java 21 services, real PostgreSQL and Kafka, Testcontainers and Toxiproxy. Controlled schedules and failure injection exercise six business invariants. A separate Python checker recalculates decisions from the recorded observations.

## Recorded result

24 acceptance-matrix experiments plus eight independent failure reproductions, four controlled defect mechanisms detected, and six independent invariants. Commands and raw evidence are linked from the release report.
