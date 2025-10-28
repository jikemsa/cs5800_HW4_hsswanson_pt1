import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CODPaymentTest {
    private final CODPayment codPayment = new CODPayment(new EmailChannel());

    @Test
    void testCOD(){
        assertEquals("Cash on Delivery",codPayment.getPaymentName());
    }
}