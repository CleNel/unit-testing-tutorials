# Unit Testing Tutorials

[![JavaScript Tests](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-js.yml/badge.svg)](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-js.yml)
[![Python Tests](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-python.yml/badge.svg)](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-python.yml)
[![Java Tests](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-java.yml/badge.svg)](https://github.com/YOUR_USERNAME/unit-testing-tutorials/actions/workflows/test-java.yml)

> **Note:** replace `YOUR_USERNAME` above with your GitHub username once this repo is pushed, so the badges point at your own Actions runs.

A hands-on tutorial for learning **unit testing fundamentals**, taught the same way in three languages: **JavaScript (Jest)**, **Python (pytest)**, and **Java (JUnit 5 + Mockito)**. Each language track implements the exact same four lessons, so you can see how one testing idea — assertions, edge cases, mocking, TDD — plays out differently (and similarly) across ecosystems.

Every lesson has passing tests, a short README explaining the concept, and a "try it yourself" prompt so you can practice rather than just read.

## Why this repo exists

Writing code without tests works fine right up until it doesn't. Unit tests give you:

- **Fast feedback** — catch a bug in seconds, not after it ships.
- **Regression safety** — change code confidently, knowing the test suite will flag anything you broke.
- **Living documentation** — a well-named test describes exactly what the code is supposed to do.

This repo is a guided tour through the core skills: writing assertions, thinking about edge cases, mocking external dependencies, and using tests to drive design (TDD).

## Learning path

Work through the lessons in order — each one builds on the last. All three language tracks cover the same four concepts:

| # | Lesson | Concept | JavaScript | Python | Java |
|---|--------|---------|------------|--------|------|
| 1 | Basic Assertions | Arrange-Act-Assert, pure functions | [source](./javascript/lessons/01-basic-assertions) | [source](./python/lessons/01_basic_assertions) | [source](./java/src/main/java/lessons/basicassertions) |
| 2 | Edge Cases | Boundary conditions, grouped & table-driven tests | [source](./javascript/lessons/02-edge-cases) | [source](./python/lessons/02_edge_cases) | [source](./java/src/main/java/lessons/edgecases) |
| 3 | Mocking | Dependency injection, faking external dependencies | [source](./javascript/lessons/03-mocking) | [source](./python/lessons/03_mocking) | [source](./java/src/main/java/lessons/mocking) |
| 4 | TDD Workflow | Red-Green-Refactor, letting tests drive design | [source](./javascript/lessons/04-tdd-workflow) | [source](./python/lessons/04_tdd_workflow) | [source](./java/src/main/java/lessons/tdd) |

Each lesson folder has its own `README.md` with the concept explanation and a "try it yourself" exercise — start there.

## Run it locally

### JavaScript (Jest)

```bash
cd javascript
npm install
npm test
```

### Python (pytest)

```bash
cd python
python -m venv .venv
source .venv/bin/activate   # on Windows: .venv\Scripts\activate
pip install -r requirements.txt
pytest
```

### Java (Maven + JUnit 5)

```bash
cd java
mvn test
```

## Continuous Integration

Every push and pull request runs the relevant test suite via GitHub Actions (see [`.github/workflows`](./.github/workflows)) — each language track has its own workflow, triggered only when files in that track change. That's what powers the badges at the top of this README.

## Repo structure

```
.
├── .github/workflows/     # CI: one workflow per language track
├── javascript/            # Jest track
│   └── lessons/01-04...
├── python/                # pytest track
│   └── lessons/01-04...
└── java/                  # Maven + JUnit 5 track
    └── src/{main,test}/java/lessons/...
```
