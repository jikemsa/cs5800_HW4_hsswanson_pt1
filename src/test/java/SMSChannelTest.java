import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SMSChannelTest {
    private final SMSChannel sms = new SMSChannel();

    @Test
    void test_notification(){
        assertEquals("SMS notification",sms.getNotificationType());
    }
}