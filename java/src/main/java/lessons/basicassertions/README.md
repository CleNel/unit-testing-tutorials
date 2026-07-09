# Lesson 1: Basic Assertions

The core building block of a unit test is an **assertion**: a statement that says "this value should equal that value." Most tests follow the **Arrange-Act-Assert (AAA)** pattern:

1. **Arrange** — set up the inputs and any objects you need.
2. **Act** — call the method you're testing.
3. **Assert** — check that the result is what you expected.

## Files

- [`StringUtils.java`](./StringUtils.java) — four small, static utility methods (`reverse`, `isPalindrome`, `capitalize`, `wordCount`).
- [`StringUtilsTest.java`](../../../../test/java/lessons/basicassertions/StringUtilsTest.java) — JUnit 5 tests using `@Nested` classes to group related tests and `Assertions.assertEquals`/`assertTrue`/`assertFalse`.

Pure functions (no side effects, same input always gives the same output) are the easiest thing to unit test — that's why we start here.

## Run it

```bash
cd java
mvn test -Dtest=StringUtilsTest
```

## Try it yourself

- Add a test for `wordCount` with a string that has no spaces at all.
- Add a new method `isBlank(String text)` that returns `true` for empty or whitespace-only strings, and write its tests *before* writing the implementation.
