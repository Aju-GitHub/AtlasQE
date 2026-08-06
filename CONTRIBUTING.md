# Contributing to AtlasQE

---

**Document Status:** Active

**Applicable Release:** v0.1.0 – Foundation

**Maintainer:** AtlasQE Engineering

---

## Welcome

Thank you for your interest in contributing to AtlasQE.

AtlasQE is an enterprise-oriented Quality Engineering platform that applies software engineering principles to test automation. Every contribution—whether code, documentation, architecture, or process improvement—should strengthen the engineering quality of the project.

Contributions are expected to follow the standards described in this document.

---

# Engineering Philosophy

AtlasQE is built on one guiding principle:

> Every engineering decision must answer **"Why?" before "How?"**

Contributors are expected to prioritize:

- Simplicity
- Maintainability
- Readability
- Scalability
- Documentation
- Reproducibility
- Engineering discipline

---

# Before You Start

Before beginning any work:

- Understand the project vision.
- Read the project README.
- Review applicable Architecture Decision Records (ADRs).
- Ensure the work has a corresponding Jira work item.
- Verify the work is marked **In Progress** before implementation begins.

---

# Development Workflow

Every contribution follows the same engineering lifecycle.

```
Vision
    ↓
Requirements
    ↓
Jira
    ↓
Feature Branch
    ↓
Implementation
    ↓
Documentation
    ↓
Commit
    ↓
Push
    ↓
Pull Request
    ↓
Review
    ↓
Merge
    ↓
Release
```

No implementation should bypass this workflow.

---

# Jira Workflow

Jira is the single source of truth for planning and execution.

Every engineering activity must be associated with a Jira work item.

Status progression:

```
To Do
    ↓
In Progress
    ↓
Done
```

A work item is considered complete only after:

- Acceptance Criteria satisfied
- Evidence attached
- Task Completion Report (TCR) added
- Pull Request merged (where applicable)

---

# Git Workflow

AtlasQE follows a feature-branch workflow.

Example:

```
main
│
├── feature/project-readme
├── feature/playwright-core
├── feature/reporting
├── feature/api-framework
└── hotfix/*
```

Development is never performed directly on the `main` branch.

---

# Branch Naming Convention

Use descriptive branch names.

Examples:

```
feature/project-readme

feature/playwright-core

feature/api-framework

feature/reporting

hotfix/login-fix
```

Branch names should clearly communicate the engineering objective.

---

# Commit Message Convention

AtlasQE follows Conventional Commits.

Examples:

```
feat(repository): establish repository foundation

docs(readme): create project README

refactor(core): improve page object design

fix(api): handle authentication failure

test(ui): add login regression tests
```

Commit messages should describe the purpose of the change rather than the files modified.

---

# Pull Request Process

Every contribution must be submitted through a Pull Request.

A Pull Request should include:

- Summary
- Engineering rationale
- Jira reference
- Testing or validation evidence
- Documentation updates
- Checklist

Pull Requests should remain focused on a single engineering objective.

---

# Documentation Requirements

Documentation is treated as a deliverable, not an afterthought.

If implementation changes the system, the relevant documentation must also be updated.

Documentation should always reflect the current state of the project.

---

# Architecture Decision Records (ADR)

Significant engineering decisions should be captured as Architecture Decision Records.

Typical examples include:

- Technology selection
- Framework architecture
- Branching strategy
- Project structure
- Build tooling
- Major design changes

Each ADR should explain:

- Context
- Decision
- Alternatives considered
- Consequences

---

# Definition of Ready (DoR)

Work is considered Ready when:

- Requirements are understood
- Acceptance Criteria are defined
- Scope is clear
- Dependencies are identified
- Jira work item is assigned

---

# Definition of Done (DoD)

Work is considered Done when:

- Acceptance Criteria satisfied
- Code reviewed
- Documentation updated
- Evidence attached
- TCR completed
- Pull Request merged
- Jira work item closed

---

# Coding Standards

Contributors are expected to:

- Write clean, readable code
- Prefer simplicity over unnecessary complexity
- Avoid unnecessary complexity
- Follow project architecture
- Maintain consistent formatting
- Keep changes focused and reviewable

---

# Reporting Issues

Bug reports should include:

- Description
- Steps to reproduce
- Expected behavior
- Actual behavior
- Environment details
- Screenshots or logs where applicable

---

# Questions and Discussions

Engineering discussions should prioritize technical reasoning.

When proposing changes, explain:

- Why the change is needed
- Alternatives considered
- Trade-offs
- Long-term impact

---

# License

By contributing to AtlasQE, you agree that your contributions will be licensed under the project's license.

---

Thank you for helping build AtlasQE.