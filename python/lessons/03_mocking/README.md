# Lesson 3: Mocking Dependencies

Some code depends on things that are slow, unreliable, or have real side effects: databases, network calls, the filesystem, the clock. Unit tests should be fast and deterministic, so instead of calling the real dependency, we substitute a **mock** — a fake version we control.

This lesson uses **dependency injection**: `Notifier` doesn't create its own `EmailClient`, it receives one in its constructor. That's what makes it possible to hand it a fake one in tests.

## Files

- [`email_client.py`](./email_client.py) — a stand-in for a real email provider (deliberately raises if actually called).
- [`notifier.py`](./notifier.py) — the class under test; depends on an injected email client.
- [`test_notifier.py`](./test_notifier.py) — tests using `unittest.mock.Mock` to create a mock, and asserting both the *return value* and *how the mock was called* (`assert_called_once_with`).

## Run it

```bash
cd python
pytest lessons/03_mocking -v
```

## Try it yourself

- Add a `notify_password_reset(user, reset_link)` method and test it with a mock, asserting the reset link appears in the email body.
- Look up `unittest.mock.patch` and use it to mock a dependency that's imported directly inside a module, rather than injected via the constructor.
