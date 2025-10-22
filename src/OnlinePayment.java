public class OnlinePayment extends PaymentMethod{
    public OnlinePayment(NotificationChannel notificationChannel) {
        super(notificationChannel);
        setPaymentName("Online Payment");
    }
}
