# Avito API Automation — Autumn 2026

[Source](https://github.com/qa-automation-engineering/avito-qa-automation-autumn-2026) · [Test cases](https://github.com/qa-automation-engineering/avito-qa-automation-autumn-2026/blob/main/TESTCASES.md) · [Live API CI](https://github.com/qa-automation-engineering/avito-qa-automation-autumn-2026/actions/runs/47755396164)

## Problem and implementation

Implement the API option of the public AvitoTech QA assignment and review the supplied screenshots.

Java 21, REST Assured, JUnit 5, Maven Wrapper and Allure. Python implements the runner, evidence collection/reporting and regression tests for this tooling. Java implements the primary API tests. Tests cover eight API operations, authorization, item lifecycle, statistics, seller consistency and negative inputs. Synthetic accounts and per-test items isolate runs; created items are cleaned up.

## Results

- 16 logical scenarios / 40 parameterized executions per full run.
- Three clean local repeats, each 40/40; actual hosted API execution 40/40.
- 3 Java safeguards and 7 Python evidence-regression checks passed in hosted CI.
- 18 static screenshot observations, documented separately from live API defects.

[Execution record](https://github.com/qa-automation-engineering/avito-qa-automation-autumn-2026/blob/main/ACCEPTANCE.md) · [Screenshot findings](https://github.com/qa-automation-engineering/avito-qa-automation-autumn-2026/blob/main/TASK1_BUGS.md)

The shared public API is used only for bounded functional checks. No load or stress tests target Avito.
