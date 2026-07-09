package lessons.mocking;

// In a real app this would call out to an email provider's API (SendGrid, SES, etc).
// It's deliberately left unimplemented here: unit tests should never actually
// send an email, so we mock this dependency instead of calling it for real.
public interface EmailClient {
    boolean send(String to, String subject, String body);
}
