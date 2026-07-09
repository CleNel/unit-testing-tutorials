# Lesson 4: The TDD Workflow (Red-Green-Refactor)

Test-Driven Development flips the usual order: you write a **failing test first**, write the **minimum code** to make it pass, then **refactor** with the safety net of that passing test. The cycle is:

1. **Red** — write a test for behavior that doesn't exist yet. Run it. It fails.
2. **Green** — write the simplest possible code to make that test pass. No more, no less.
3. **Refactor** — clean up the code (and/or the test) now that you have a passing test guarding against regressions.

This lesson builds a **Roman numeral converter** (`RomanNumerals.toRoman(int)`) using that cycle. The final code is in [`RomanNumerals.java`](./RomanNumerals.java) and [`RomanNumeralsTest.java`](../../../../test/java/lessons/tdd/RomanNumeralsTest.java), but here's how it was actually built, step by step:

## The walkthrough

**Step 1 — Red.** Start with the simplest possible case:
```java
@Test
void convertsOneToI() {
    assertEquals("I", RomanNumerals.toRoman(1));
}
```
`RomanNumerals.toRoman` doesn't exist yet, so this fails to even compile — which counts as "red."

**Step 2 — Green.** Write the dumbest thing that passes:
```java
public static String toRoman(int number) {
    return "I";
}
```

**Step 3 — Red again.** Add a test the dumb implementation can't pass:
```java
@Test
void convertsThreeToIIIRepeatsASymbol() {
    assertEquals("III", RomanNumerals.toRoman(3));
}
```

**Step 4 — Green.** Generalize just enough:
```java
public static String toRoman(int number) {
    return "I".repeat(number);
}
```

**Step 5 — Red again.** Introduce subtractive notation, which breaks the repeat-I approach:
```java
@Test
void convertsFourToIVSubtractiveNotation() {
    assertEquals("IV", RomanNumerals.toRoman(4));
}
```

**Step 6 — Green, then Refactor.** This is where the real algorithm emerges: an ordered map of value/symbol pairs (`1000 → "M"`, `900 → "CM"`, ... `1 → "I"`), greedily subtracting the largest value that fits. Once that table-driven approach is in place, all the earlier tests (1, 3, 4) *and* new ones (9, 58, 1994, 3999) pass — and because the tests already existed, refactoring the naive implementation into the table-driven one was safe: any regression would have immediately turned a test red.

**Step 7 — Edge cases.** Finally, add validation tests for invalid input (0, negative numbers, numbers above 3999 which classical Roman numerals can't represent) and the corresponding guard clause. Note that unlike the JavaScript/Python versions, there's no "rejects non-integers" test here — Java's static type system (`int number`) makes that case impossible to reach in the first place. That's a useful cross-language observation: some edge cases are eliminated by the type system instead of by a test.

## Run it

```bash
cd java
mvn test -Dtest=RomanNumeralsTest
```

## Try it yourself

- Delete the implementation and rebuild it yourself, test-by-test, following the same red-green-refactor steps above *before* looking at the final file.
- Add TDD for the reverse operation: `fromRoman(String text)` that parses a Roman numeral string back into an int.
