# Lesson 3: Mocking Dependencies

Some code depends on things that are slow, unreliable, or have real side effects: databases, network calls, the filesystem, the clock. Unit tests should be fast and deterministic, so instead of calling the real dependency, we substitute a **mock** — a fake version we control.

This lesson uses **dependency injection**: `Notifier` doesn't create its own `EmailClient`, it receives one in its constructor. That's what makes it possible to hand it a fake one in tests.

## Files

- [`emailClient.js`](./emailClient.js) — a stand-in for a real email provider (deliberately throws if actually called).
- [`notifier.js`](./notifier.js) — the class under test; depends on an injected email client.
- [`notifier.test.js`](./notifier.test.js) — tests using `jest.fn()` to create a mock, and asserting both the *return value* and *how the mock was called* (`toHaveBeenCalledWith`).

## Run it

```bash
cd javascript
npm test -- lessons/03-mocking
```

## Try it yourself

- Add a `notifyPasswordReset(user, resetLink)` method and test it with a mock, asserting the reset link appears in the email body.
- Make the mock's `send` reject with a `Promise` instead of throwing synchronously, and adapt `Notifier` to be `async` — how does the test change?
