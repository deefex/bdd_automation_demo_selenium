# BDD Automation Demo (Selenium + Cucumber + JUnit 5)

[![CI](https://github.com/deefex/bdd_automation_demo_selenium/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/deefex/bdd_automation_demo_selenium/actions/workflows/ci.yml)

This repo demonstrates concise BDD specification automation in Java with:

- Selenium WebDriver
- Cucumber-JVM
- JUnit 5 (JUnit Platform engine)
- PicoContainer for dependency injection/shared test state

## Scenarios

- ParaBank: successful login with valid credentials (`john` / `demo`)
- the-internet: dynamic loading reveals `Hello World!`

## Project layout

- `src/test/resources/features`: Gherkin feature files
- `src/test/java/com/deefex/bdd/steps`: step definitions
- `src/test/java/com/deefex/bdd/pages`: page objects
- `src/test/java/com/deefex/bdd/config`: test context + WebDriver factory
- `src/test/java/com/deefex/bdd/hooks`: Cucumber hooks
- `src/test/java/com/deefex/bdd/RunCucumberTest.java`: suite runner

## Run tests

```bash
mvn test
```

Run headed mode:

```bash
mvn test -Dheadless=false
```

## Run repo-wide quality checks (lint + static analysis)

```bash
mvn -DskipTests verify
```

This runs:

- Checkstyle (style/lint checks)
- SpotBugs (static bug analysis)
- Compile/package lifecycle validations

## Notes on dependency injection

`TestContext` is injected into hooks and page objects through PicoContainer, which keeps browser session state shared across steps in the same scenario while remaining isolated between scenarios.
