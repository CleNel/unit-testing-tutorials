class Notifier:
    def __init__(self, email_client):
        self.email_client = email_client

    def notify_welcome(self, user):
        if not user.get("email"):
            raise ValueError("User has no email address")
        return self.email_client.send(
            user["email"],
            "Welcome!",
            f"Hi {user['name']}, thanks for signing up.",
        )
