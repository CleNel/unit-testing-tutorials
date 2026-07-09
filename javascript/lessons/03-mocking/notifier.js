class Notifier {
  constructor(emailClient) {
    this.emailClient = emailClient;
  }

  notifyWelcome(user) {
    if (!user.email) {
      throw new Error("User has no email address");
    }
    return this.emailClient.send(
      user.email,
      "Welcome!",
      `Hi ${user.name}, thanks for signing up.`
    );
  }
}

module.exports = { Notifier };
