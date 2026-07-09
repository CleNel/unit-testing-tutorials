from unittest.mock import Mock

import pytest

from notifier import Notifier


class TestNotifyWelcome:
    def test_sends_a_welcome_email_through_the_injected_client(self):
        # Arrange: a fake EmailClient that just records calls instead of
        # doing real network I/O. This is a "mock" — a stand-in dependency
        # we can inspect after the fact.
        fake_email_client = Mock()
        fake_email_client.send.return_value = True
        notifier = Notifier(fake_email_client)
        user = {"name": "Ada", "email": "ada@example.com"}

        # Act
        result = notifier.notify_welcome(user)

        # Assert: check both the return value AND that the mock was called
        # correctly — this is the key benefit of mocking: we can verify
        # *how* a dependency was used, not just what came back.
        assert result is True
        fake_email_client.send.assert_called_once_with(
            "ada@example.com",
            "Welcome!",
            "Hi Ada, thanks for signing up.",
        )

    def test_does_not_call_email_client_when_user_has_no_email(self):
        fake_email_client = Mock()
        notifier = Notifier(fake_email_client)

        with pytest.raises(ValueError, match="User has no email address"):
            notifier.notify_welcome({"name": "Bob"})

        fake_email_client.send.assert_not_called()

    def test_propagates_an_error_if_the_email_client_fails(self):
        fake_email_client = Mock()
        fake_email_client.send.side_effect = RuntimeError("SMTP timeout")
        notifier = Notifier(fake_email_client)
        user = {"name": "Ada", "email": "ada@example.com"}

        with pytest.raises(RuntimeError, match="SMTP timeout"):
            notifier.notify_welcome(user)
