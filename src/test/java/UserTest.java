import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User newUser = new User(new OnlinePayment(new EmailChannel()));
    @Test
    void getPaymentMethod() {
        assertEquals("Online Payment",newUser.getPaymentMethod().getPaymentName());
    }

    @Test
    void setPaymentMethod() {
        newUser.setPaymentMethod(new BitcoinPayment(new PushChannel()));
        assertEquals("Bitcoin Payment",newUser.getPaymentMethod().getPaymentName());
    }

    @Test
    void mayPayment() {
        newUser.mayPayment();
        IO.println(newUser.getPaymentMethod().getPaymentName()+":"+newUser.getPaymentMethod().getNotificationChannel().getNotificationType());
    }
}