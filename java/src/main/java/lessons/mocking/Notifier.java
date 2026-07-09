package lessons.mocking;

public class Notifier {

    private final EmailClient emailClient;

    public Notifier(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public boolean notifyWelcome(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("User has no email address");
        }
        return emailClient.send(
                user.getEmail(),
                "Welcome!",
                "Hi " + user.getName() + ", thanks for signing up.");
    }
}
