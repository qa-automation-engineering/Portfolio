# QA Automation & Performance Portfolio

Java automation, API and database verification, browser journeys and performance diagnosis.

[Русский](README_RU.md) · [Profile](https://github.com/qa-automation-engineering) · [Skills and evidence](skills/evidence-matrix.md) · [Certificate](Certificates/README.md)

## Projects

| Project | What to inspect | Results |
|---|---|---|
| **[Banking Performance Lab](projects/banking-performance.md)** | Load model, SQL optimization, JVM telemetry, reproducible comparison | p95 **23 → 10 ms**, three repeats per version; real 30-minute soak |
| **[Avito API Automation](projects/avito-api.md)** | API coverage, test isolation, failure evidence, Allure and CI | **16 scenarios / 40 executions** per full run; live CI passed |
| **[Banking E2E Automation](projects/banking-e2e.md)** | Role-based UI/API/DB checks, BDD and browser regression | **122 unique cases / 244 hosted executions**, Chrome and Edge |

The performance figures describe the documented local setup: 100,000 applications, seed 42, 2 journeys/s. Raw measurements and limitations are available in the project.

Each project has its own source repository. This catalogue links implementation, run instructions and evidence without duplicating code.

## Project standard

A complete case explains the problem, implementation choices, run command, actual results and limits. [Project card](templates/project-card.md) · [README template](templates/project-readme.md).
