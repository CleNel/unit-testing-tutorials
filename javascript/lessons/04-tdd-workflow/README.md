# Lesson 4: The TDD Workflow (Red-Green-Refactor)

Test-Driven Development flips the usual order: you write a **failing test first**, write the **minimum code** to make it pass, then **refactor** with the safety net of that passing test. The cycle is:

1. **Red** — write a test for behavior that doesn't exist yet. Run it. It fails.
2. **Green** — write the simplest possible code to make that test pass. No more, no less.
3. **Refactor** — clean up the code (and/or the test) now that you have a passing test guarding against regressions.

This lesson builds a **Roman numeral converter** (`toRoman(number)`) using that cycle. The final code is in [`romanNumerals.js`](./romanNumerals.js) and [`romanNumerals.test.js`](./romanNumerals.test.js), but here's how it was actually built, step by step:

## The walkthrough

**Step 1 — Red.** Start with the simplest possible case:
```js
it("converts 1 to I", () => {
  expect(toRoman(1)).toBe("I");
});
```
`toRoman` doesn't exist yet, so this fails immediately.

**Step 2 — Green.** Write the dumbest thing that passes:
```js
function toRoman(number) {
  return "I";
}
```
Silly, but it's honest — we haven't proven anything more yet.

**Step 3 — Red again.** Add a test that the dumb implementation can't pass:
```js
it("converts 3 to III (repeats a symbol)", () => {
  expect(toRoman(3)).toBe("III");
});
```

**Step 4 — Green.** Generalize just enough:
```js
function toRoman(number) {
  return "I".repeat(number);
}
```
This now passes both tests.

**Step 5 — Red again.** Introduce subtractive notation, which breaks the repeat-I approach:
```js
it("converts 4 to IV (subtractive notation)", () => {
  expect(toRoman(4)).toBe("IV");
});
```

**Step 6 — Green, then Refactor.** This is where the real algorithm emerges: a table of value/symbol pairs (`1000 → "M"`, `900 → "CM"`, ... `1 → "I"`), greedily subtracting the largest value that fits. Once that table-driven approach is in place, all the earlier tests (1, 3, 4) *and* new ones (9, 58, 1994, 3999) pass — and because the tests already existed, refactoring the naive implementation into the table-driven one was safe: any regression would have immediately turned a test red.

**Step 7 — Edge cases.** Finally, add validation tests for invalid input (0, negative numbers, non-integers, numbers above 3999 which classical Roman numerals can't represent) and the corresponding guard clause.

## Run it

```bash
cd javascript
npm test -- lessons/04-tdd-workflow
```

## Try it yourself

- Delete the implementation and rebuild it yourself, test-by-test, following the same red-green-refactor steps above *before* looking at the final file.
- Add TDD for the reverse operation: `fromRoman(str)` that parses a Roman numeral string back into a number.
