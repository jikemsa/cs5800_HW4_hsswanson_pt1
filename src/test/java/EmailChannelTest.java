import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmailChannelTest {
    private final EmailChannel email = new EmailChannel();

    @Test
    void test_notification(){
        assertEquals("Email notification",email.getNotificationType());
    }

}