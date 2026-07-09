// In a real app this would call out to an email provider's API (SendGrid, SES, etc).
// It's deliberately left unimplemented here: unit tests should never actually
// send an email, so we mock this dependency instead of calling it for real.
class EmailClient {
  send(_to, _subject, _body) {
    throw new Error("EmailClient.send() would perform real network I/O");
  }
}

module.exports = { EmailClient };
