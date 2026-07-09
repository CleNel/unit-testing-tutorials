# Lesson 2: Edge Cases & Test Organization

Real bugs live at the **boundaries**: zero, negative numbers, empty collections, the exact limit of an allowed range. A test suite that only checks the "happy path" misses most of what actually breaks in production.

This lesson also introduces two organizational tools:

- **Grouped tests** (`describe` blocks) — keep related tests together and give them a shared, readable name in the test output.
- **Table-driven tests** (`it.each`) — run the same assertion logic across many input/output pairs without copy-pasting.

## Files

- [`bankAccount.js`](./bankAccount.js) — a `BankAccount` class with `deposit`/`withdraw`, including validation and a custom `InsufficientFundsError`.
- [`bankAccount.test.js`](./bankAccount.test.js) — tests covering the happy path *and* the edges: zero amounts, negative amounts, withdrawing the exact balance, overdrawing.

## Run it

```bash
cd javascript
npm test -- lessons/02-edge-cases
```

## Try it yourself

- Add a `transferTo(otherAccount, amount)` method and write its edge-case tests first: what happens transferring more than the balance? Transferring to yourself?
- Add a test for depositing a very large number — does anything overflow?
