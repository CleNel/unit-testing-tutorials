const { Notifier } = require("./notifier");

describe("Notifier.notifyWelcome", () => {
  it("sends a welcome email through the injected email client", () => {
    // Arrange: a fake EmailClient that just records calls instead of
    // doing real network I/O. This is a "mock" — a stand-in dependency
    // we can inspect after the fact.
    const fakeEmailClient = { send: jest.fn().mockReturnValue(true) };
    const notifier = new Notifier(fakeEmailClient);
    const user = { name: "Ada", email: "ada@example.com" };

    // Act
    const result = notifier.notifyWelcome(user);

    // Assert: check both the return value AND that the mock was called
    // correctly — this is the key benefit of mocking: we can verify
    // *how* a dependency was used, not just what came back.
    expect(result).toBe(true);
    expect(fakeEmailClient.send).toHaveBeenCalledTimes(1);
    expect(fakeEmailClient.send).toHaveBeenCalledWith(
      "ada@example.com",
      "Welcome!",
      "Hi Ada, thanks for signing up."
    );
  });

  it("does not call the email client when the user has no email", () => {
    const fakeEmailClient = { send: jest.fn() };
    const notifier = new Notifier(fakeEmailClient);

    expect(() => notifier.notifyWelcome({ name: "Bob" })).toThrow(
      "User has no email address"
    );
    expect(fakeEmailClient.send).not.toHaveBeenCalled();
  });

  it("propagates an error if the email client fails", () => {
    const fakeEmailClient = {
      send: jest.fn().mockImplementation(() => {
        throw new Error("SMTP timeout");
      }),
    };
    const notifier = new Notifier(fakeEmailClient);
    const user = { name: "Ada", email: "ada@example.com" };

    expect(() => notifier.notifyWelcome(user)).toThrow("SMTP timeout");
  });
});
