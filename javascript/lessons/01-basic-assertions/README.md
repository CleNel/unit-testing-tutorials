# Lesson 1: Basic Assertions

The core building block of a unit test is an **assertion**: a statement that says "this value should equal that value." Most tests follow the **Arrange-Act-Assert (AAA)** pattern:

1. **Arrange** — set up the inputs and any objects you need.
2. **Act** — call the function or method you're testing.
3. **Assert** — check that the result is what you expected.

## Files

- [`stringUtils.js`](./stringUtils.js) — four small, pure functions (`reverse`, `isPalindrome`, `capitalize`, `wordCount`).
- [`stringUtils.test.js`](./stringUtils.test.js) — Jest tests using `describe`/`it` blocks and `expect(...).toBe(...)` assertions.

Pure functions (no side effects, same input always gives the same output) are the easiest thing to unit test — that's why we start here.

## Run it

```bash
cd javascript
npm test -- lessons/01-basic-assertions
```

## Try it yourself

- Add a test for `wordCount` with a string that has no spaces at all.
- Add a new function `isBlank(str)` that returns `true` for empty or whitespace-only strings, and write its tests *before* writing the implementation.
