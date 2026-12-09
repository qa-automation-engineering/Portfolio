# Banking Performance Engineering Lab

[Source](https://github.com/qa-automation-engineering/banking-performance-engineering-lab) · [Run instructions](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/docs/REPRODUCIBILITY.md) · [Test strategy](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/docs/PERFORMANCE_TEST_STRATEGY.md) · [Results](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/reports/results.json)

## Problem and implementation

Measure a mortgage API with realistic read/write journeys, identify a PostgreSQL query bottleneck and compare an index change under fixed conditions.

Implementation: Spring Boot / PostgreSQL service, seeded synthetic datasets, Gatling Java scenarios, JMeter controls, resource guards, Prometheus/Grafana monitoring and automated result analysis.

**Language responsibilities:** Java implements the service and Gatling scenarios; JMeter provides complementary load plans; Python implements data generation, lab orchestration, monitoring helpers and result analysis.

## Results

| Measure | Baseline | Optimized |
|---|---:|---:|
| Median p95 across three runs | 23 ms | 10 ms |
| Median p99 across three runs | 31 ms | 15 ms |

100,000 applications, seed 42, 2 journeys/s; same measured JAR and load parameters. Additional checks include a 30-minute soak, 1M-row data validation and a deliberately failing latency gate.

[SQL and JVM diagnosis](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/docs/JFR_ANALYSIS.md) · [Evidence index](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/blob/main/EVIDENCE_INDEX.md) · [Actual CI](https://github.com/qa-automation-engineering/banking-performance-engineering-lab/actions/runs/47553031803)

Results describe a local workstation. Native deployment is verified; Docker runtime execution is not verified. Capacity results are bounded by the configured safety limit.
