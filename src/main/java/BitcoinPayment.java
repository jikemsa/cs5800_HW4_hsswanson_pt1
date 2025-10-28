public class BitcoinPayment extends PaymentMethod{
    public BitcoinPayment(NotificationChannel notificationChannel) {
        super(notificationChannel);
        setPaymentName("Bitcoin Payment");
    }
}
