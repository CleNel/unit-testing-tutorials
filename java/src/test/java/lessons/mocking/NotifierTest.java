package lessons.mocking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class NotifierTest {

    @Test
    void sendsAWelcomeEmailThroughTheInjectedClient() {
        // Arrange: a Mockito mock stands in for the real EmailClient so this
        // test never performs real network I/O.
        EmailClient fakeEmailClient = mock(EmailClient.class);
        when(fakeEmailClient.send(eq("ada@example.com"), eq("Welcome!"),
                eq("Hi Ada, thanks for signing up."))).thenReturn(true);
        Notifier notifier = new Notifier(fakeEmailClient);
        User user = new User("Ada", "ada@example.com");

        // Act
        boolean result = notifier.notifyWelcome(user);

        // Assert: check both the return value AND that the mock was called
        // correctly — this is the key benefit of mocking: we can verify
        // *how* a dependency was used, not just what came back.
        assertTrue(result);
        verify(fakeEmailClient, times(1))
                .send("ada@example.com", "Welcome!", "Hi Ada, thanks for signing up.");
    }

    @Test
    void doesNotCallEmailClientWhenUserHasNoEmail() {
        EmailClient fakeEmailClient = mock(EmailClient.class);
        Notifier notifier = new Notifier(fakeEmailClient);
        User user = new User("Bob", "");

        assertThrows(IllegalArgumentException.class, () -> notifier.notifyWelcome(user));
        verifyNoInteractions(fakeEmailClient);
    }

    @Test
    void propagatesAnErrorIfTheEmailClientFails() {
        EmailClient fakeEmailClient = mock(EmailClient.class);
        when(fakeEmailClient.send("ada@example.com", "Welcome!",
                "Hi Ada, thanks for signing up."))
                .thenThrow(new RuntimeException("SMTP timeout"));
        Notifier notifier = new Notifier(fakeEmailClient);
        User user = new User("Ada", "ada@example.com");

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> notifier.notifyWelcome(user));
        assertEquals("SMTP timeout", exception.getMessage());
    }
}
