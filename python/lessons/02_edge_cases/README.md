# Lesson 2: Edge Cases & Test Organization

Real bugs live at the **boundaries**: zero, negative numbers, empty collections, the exact limit of an allowed range. A test suite that only checks the "happy path" misses most of what actually breaks in production.

This lesson also introduces two organizational tools:

- **Grouped tests** (test classes) — keep related tests together under a shared, readable name.
- **Table-driven tests** (`@pytest.mark.parametrize`) — run the same assertion logic across many input/output pairs without copy-pasting.

## Files

- [`bank_account.py`](./bank_account.py) — a `BankAccount` class with `deposit`/`withdraw`, including validation and a custom `InsufficientFundsError`.
- [`test_bank_account.py`](./test_bank_account.py) — tests covering the happy path *and* the edges: zero amounts, negative amounts, withdrawing the exact balance, overdrawing. Uses `pytest.raises` to assert exceptions.

## Run it

```bash
cd python
pytest lessons/02_edge_cases -v
```

## Try it yourself

- Add a `transfer_to(other_account, amount)` method and write its edge-case tests first: what happens transferring more than the balance? Transferring to yourself?
- Add a test for depositing a very large number.
