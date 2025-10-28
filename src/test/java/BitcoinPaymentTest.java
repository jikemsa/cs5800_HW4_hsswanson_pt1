import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BitcoinPaymentTest {
    private final BitcoinPayment bitcoinPayment = new BitcoinPayment(new EmailChannel());

    @Test
    void testBitcoin(){
        assertEquals("Bitcoin Payment",bitcoinPayment.getPaymentName());
    }
}