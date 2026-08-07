# Project Structure Standard

## Purpose

This document defines the official project structure standard for AtlasQE.

Its purpose is to ensure that every package, class, and resource introduced into the framework follows a consistent architectural approach based on engineering responsibilities rather than convenience.

---

## Scope

This standard applies to:

- Java packages
- Java classes
- Resources
- Future framework modules
- All contributors to AtlasQE

---

## Guiding Principles

AtlasQE follows a responsibility-driven architecture.

Packages are created only when a concrete engineering capability requires them.

Classes are placed according to their primary responsibility.

The architecture evolves together with the framework rather than anticipating future features.

---

## Current Package Structure

src/main/java/io/github/aju/

- core
- config
- driver
- utils

---

## Package Responsibilities

### core

Contains the fundamental framework components.

Examples:

- BaseTest
- Framework initialization
- Execution lifecycle
- Shared framework behaviour

---

### config

Contains framework configuration.

Examples:

- ConfigLoader
- EnvironmentManager
- Property loading
- Environment selection

---

### driver

Contains browser automation infrastructure.

Examples:

- BrowserManager
- PlaywrightFactory
- Browser lifecycle management
- Browser context management

---

### utils

Contains reusable utility classes that are independent of framework behaviour.

Examples:

- DateUtils
- FileUtils
- StringUtils

Utilities should never contain framework business logic.

---

## Package Design Rules

- Every package must represent a single engineering responsibility.
- Classes must be placed according to responsibility rather than convenience or technology.
- Empty packages should not be created in anticipation of future work.
- New packages are introduced only when a concrete engineering capability requires them.
- Utility classes must remain framework-agnostic. If a class belongs to browser automation, API testing, reporting, configuration, authentication, or another framework capability, it should be placed within that capability rather than in `utils`.
- The `utils` package must never become a miscellaneous collection of unrelated helper classes.

---

## Future Evolution

As AtlasQE grows, additional packages may be introduced, including:

- api
- database
- reporting
- exceptions
- factory

These packages will only be created when their corresponding capabilities are implemented.

---

## Related Standards

- Engineering Standards
- Coding Standards
- Documentation Standards