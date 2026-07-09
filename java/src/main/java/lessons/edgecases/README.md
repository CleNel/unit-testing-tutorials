# Lesson 2: Edge Cases & Test Organization

Real bugs live at the **boundaries**: zero, negative numbers, empty collections, the exact limit of an allowed range. A test suite that only checks the "happy path" misses most of what actually breaks in production.

This lesson also introduces two organizational tools:

- **Grouped tests** (`@Nested` classes) — keep related tests together under a shared, readable name.
- **Table-driven tests** (`@ParameterizedTest` + `@CsvSource`) — run the same assertion logic across many input/output pairs without copy-pasting.

## Files

- [`BankAccount.java`](./BankAccount.java) — a `BankAccount` class with `deposit`/`withdraw`, including validation and a custom `InsufficientFundsException`.
- [`InsufficientFundsException.java`](./InsufficientFundsException.java) — a custom unchecked exception for a domain-specific failure.
- [`BankAccountTest.java`](../../../../test/java/lessons/edgecases/BankAccountTest.java) — tests covering the happy path *and* the edges: zero amounts, negative amounts, withdrawing the exact balance, overdrawing.

## Run it

```bash
cd java
mvn test -Dtest=BankAccountTest
```

## Try it yourself

- Add a `transferTo(BankAccount other, double amount)` method and write its edge-case tests first: what happens transferring more than the balance? Transferring to yourself?
- Add a test for depositing a very large number.
