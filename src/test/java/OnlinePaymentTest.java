import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OnlinePaymentTest {
    private OnlinePayment payment = new OnlinePayment(new EmailChannel());


    @Test
    void testOnline(){
        assertEquals("Online Payment", payment.getPaymentName());
    }
}