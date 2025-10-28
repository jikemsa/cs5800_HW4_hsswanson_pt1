import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentMethodTest {

    private PaymentMethod payment = new OnlinePayment(new PushChannel());
    @Test
    void testPaymentName() { //if this fails, getter or setter is busted
        assertEquals("Online Payment",payment.getPaymentName());
    }



    @Test
    void getNotificationChannel() {
        assertEquals("Push Notification",payment.getNotificationChannel().getNotificationType());
    }

    @Test
    void setNotificationChannel() {
        payment.setNotificationChannel(new EmailChannel());
        assertEquals("Email notification", payment.getNotificationChannel().getNotificationType());
    }

    @Test
    void pay() {
        IO.println("Sanity check (This is why we write better code for easier tests):");
        payment.pay();
        IO.println(payment.getPaymentName());
        IO.println(payment.getNotificationChannel().getNotificationType());
    }
}