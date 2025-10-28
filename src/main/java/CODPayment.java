public class CODPayment extends PaymentMethod{

    public CODPayment(NotificationChannel notificationChannel) {
        super(notificationChannel);
        super.setPaymentName("Cash on Delivery");
    }


}
