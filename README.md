# QA Automation & Performance Portfolio

API and browser automation, reproducible load experiments, database diagnostics and reliability checks.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [Certificate](Certificates/README.md)

## Load testing and diagnostics

| Project | Focus | Verified result |
|---|---|---|
| **[LoadTrace QA](projects/loadtrace-qa.md)** · [demo](https://qa-automation-engineering.github.io/loadtrace-qa/) | Go application for load experiments, live reports, CI thresholds and LLM evaluation | Built-in SQLite case: p99 **3,001 → 122 ms** |
| **[Banking Performance Lab](projects/banking-performance.md)** | Gatling/JMeter load model, SQL optimization and JVM telemetry | Three runs per version: median p95 **23 → 10 ms**; 30-minute soak |

## API and browser automation

| Project | Focus | Verified result |
|---|---|---|
| **[Banking E2E Automation](projects/banking-e2e.md)** | Role-based UI/API/database and BDD checks on a synthetic mortgage application | **122 unique cases / 244 hosted executions** |
| **[API Access Control & Reliability Lab](projects/api-access-control.md)** | Key lifecycle, tenant isolation, quotas and outage behavior | **30 JUnit methods, 16 schema checks, 4/4 controlled defects detected** |
| **[Avito API Automation](projects/avito-api.md)** | API option of a public QA assignment, test isolation and failure evidence | **16 scenarios / 40 executions** per full API run |

Select a project to see its source, run instructions, measurements and limits. The labs use synthetic data; the Avito work is an independent response to a public assignment.

[Project card](templates/project-card.md) · [README template](templates/project-readme.md).
