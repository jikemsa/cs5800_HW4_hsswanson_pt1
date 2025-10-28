import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationChannelTest {

    private EmailChannel email = new EmailChannel();
    @Test
    void getNotificationType() {
        assertEquals("Email notification",email.getNotificationType());
    }

    @Test
    void setNotificationType() {
        email.setNotificationType("Test Channel");
        assertEquals("Test Channel",email.getNotificationType());
    }

    //For future reference: do pre-processing seperate from the print in order to factor better for tests.
}