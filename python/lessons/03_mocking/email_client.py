# In a real app this would call out to an email provider's API (SendGrid, SES, etc).
# It's deliberately left unimplemented here: unit tests should never actually
# send an email, so we mock this dependency instead of calling it for real.
class EmailClient:
    def send(self, to, subject, body):
        raise NotImplementedError("EmailClient.send() would perform real network I/O")
