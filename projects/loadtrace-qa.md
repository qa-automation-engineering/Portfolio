# LoadTrace QA

[Source](https://github.com/qa-automation-engineering/loadtrace-qa) · [Interactive recorded demo](https://qa-automation-engineering.github.io/loadtrace-qa/) · [Release](https://github.com/qa-automation-engineering/loadtrace-qa/releases/latest) · [Run instructions](https://github.com/qa-automation-engineering/loadtrace-qa#quick-start)

## Problem and implementation

A successful HTTP response can still arrive too late. LoadTrace QA runs controlled k6 workloads, displays request latency, throughput and errors together, compares baseline and candidate runs, and records evidence for CI thresholds. A separate LLM evaluation checks deterministic answer rules, latency and token use.

Go service, SQLite history, TypeScript/React browser dashboard, versioned HTTP API and CI action. The hosted demo presents recorded data immediately; running a new test requires the local application.

## Result

In the built-in SQLite connection-pool case, p99 changed from **3,001 ms to 122 ms** under the same workload after the pool contention was corrected. [Recorded report](https://github.com/qa-automation-engineering/loadtrace-qa/blob/main/docs/evidence/browser-report.html) · [Validation](https://github.com/qa-automation-engineering/loadtrace-qa/blob/main/docs/validation.md).

The result concerns the included demonstration, not an external production service. Connect external targets only with authorization; telemetry-based diagnosis requires a compatible observation endpoint.
