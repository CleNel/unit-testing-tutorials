# Lesson 1: Basic Assertions

The core building block of a unit test is an **assertion**: a statement that says "this value should equal that value." Most tests follow the **Arrange-Act-Assert (AAA)** pattern:

1. **Arrange** — set up the inputs and any objects you need.
2. **Act** — call the function or method you're testing.
3. **Assert** — check that the result is what you expected.

## Files

- [`string_utils.py`](./string_utils.py) — four small, pure functions (`reverse`, `is_palindrome`, `capitalize`, `word_count`).
- [`test_string_utils.py`](./test_string_utils.py) — pytest tests grouped into classes, using plain `assert` statements (pytest rewrites these to give readable failure messages, no special matcher API needed).

Pure functions (no side effects, same input always gives the same output) are the easiest thing to unit test — that's why we start here.

## Run it

```bash
cd python
pytest lessons/01_basic_assertions -v
```

## Try it yourself

- Add a test for `word_count` with a string that has no spaces at all.
- Add a new function `is_blank(text)` that returns `True` for empty or whitespace-only strings, and write its tests *before* writing the implementation.
