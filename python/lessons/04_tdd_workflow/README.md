# Lesson 4: The TDD Workflow (Red-Green-Refactor)

Test-Driven Development flips the usual order: you write a **failing test first**, write the **minimum code** to make it pass, then **refactor** with the safety net of that passing test. The cycle is:

1. **Red** — write a test for behavior that doesn't exist yet. Run it. It fails.
2. **Green** — write the simplest possible code to make that test pass. No more, no less.
3. **Refactor** — clean up the code (and/or the test) now that you have a passing test guarding against regressions.

This lesson builds a **Roman numeral converter** (`to_roman(number)`) using that cycle. The final code is in [`roman_numerals.py`](./roman_numerals.py) and [`test_roman_numerals.py`](./test_roman_numerals.py), but here's how it was actually built, step by step:

## The walkthrough

**Step 1 — Red.** Start with the simplest possible case:
```python
def test_converts_1_to_I(self):
    assert to_roman(1) == "I"
```
`to_roman` doesn't exist yet, so this fails immediately.

**Step 2 — Green.** Write the dumbest thing that passes:
```python
def to_roman(number):
    return "I"
```
Silly, but it's honest — we haven't proven anything more yet.

**Step 3 — Red again.** Add a test the dumb implementation can't pass:
```python
def test_converts_3_to_III_repeats_a_symbol(self):
    assert to_roman(3) == "III"
```

**Step 4 — Green.** Generalize just enough:
```python
def to_roman(number):
    return "I" * number
```
This now passes both tests.

**Step 5 — Red again.** Introduce subtractive notation, which breaks the repeat-I approach:
```python
def test_converts_4_to_IV_subtractive_notation(self):
    assert to_roman(4) == "IV"
```

**Step 6 — Green, then Refactor.** This is where the real algorithm emerges: a table of value/symbol pairs (`1000 → "M"`, `900 → "CM"`, ... `1 → "I"`), greedily subtracting the largest value that fits. Once that table-driven approach is in place, all the earlier tests (1, 3, 4) *and* new ones (9, 58, 1994, 3999) pass — and because the tests already existed, refactoring the naive implementation into the table-driven one was safe: any regression would have immediately turned a test red.

**Step 7 — Edge cases.** Finally, add validation tests for invalid input (0, negative numbers, non-integers, numbers above 3999 which classical Roman numerals can't represent) and the corresponding guard clause.

## Run it

```bash
cd python
pytest lessons/04_tdd_workflow -v
```

## Try it yourself

- Delete the implementation and rebuild it yourself, test-by-test, following the same red-green-refactor steps above *before* looking at the final file.
- Add TDD for the reverse operation: `from_roman(text)` that parses a Roman numeral string back into a number.
