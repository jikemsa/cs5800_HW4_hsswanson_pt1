import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PushChannelTest {
    private final PushChannel push = new PushChannel();

    @Test
    void test_notification(){
        assertEquals("Push Notification",push.getNotificationType());
    }

}