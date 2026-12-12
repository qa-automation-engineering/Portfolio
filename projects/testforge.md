# QA TestForge — Java API test generation

[Source](https://github.com/qa-automation-engineering/qa-testforge) · [Windows release 0.2.2](https://github.com/qa-automation-engineering/qa-testforge/releases/tag/v0.2.2) · [Architecture](https://github.com/qa-automation-engineering/qa-testforge/blob/main/docs/ARCHITECTURE.md) · [Supported scope](https://github.com/qa-automation-engineering/qa-testforge/blob/main/docs/LIMITATIONS.md)

## Engineering problem

Turn supported API definitions into reviewable Java contract tests while making missing data and unsupported cases visible before execution.

## Implementation

A local Go application imports supported OpenAPI 3.0/3.1 and Postman 2.1 documents, prepares a test plan and generates Java 21 REST Assured code with JUnit 5 or TestNG and a Maven project. The browser workspace supports review, generation, compilation, execution and report export.

The generator runs as a portable Windows executable. Compiling and running generated Java tests requires a JDK and Maven. Supported schema and workflow boundaries are documented with the source.
