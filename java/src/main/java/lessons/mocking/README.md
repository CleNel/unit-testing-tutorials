# Lesson 3: Mocking Dependencies

Some code depends on things that are slow, unreliable, or have real side effects: databases, network calls, the filesystem, the clock. Unit tests should be fast and deterministic, so instead of calling the real dependency, we substitute a **mock** — a fake version we control.

This lesson uses **dependency injection**: `Notifier` doesn't create its own `EmailClient`, it receives one through its constructor (as an interface). That's what makes it possible to hand it a mock in tests.

## Files

- [`EmailClient.java`](./EmailClient.java) — an interface standing in for a real email provider.
- [`Notifier.java`](./Notifier.java) — the class under test; depends on an injected `EmailClient`.
- [`User.java`](./User.java) — a small data holder.
- [`NotifierTest.java`](../../../../test/java/lessons/mocking/NotifierTest.java) — tests using **Mockito** (`mock()`, `when(...).thenReturn(...)`, `verify(...)`) to create a mock and assert both the *return value* and *how the mock was called*.

## Run it

```bash
cd java
mvn test -Dtest=NotifierTest
```

## Try it yourself

- Add a `notifyPasswordReset(User user, String resetLink)` method and test it with a mock, asserting the reset link appears in the email body.
- Use Mockito's `ArgumentCaptor` to capture and inspect the exact email body passed to `send(...)`.
