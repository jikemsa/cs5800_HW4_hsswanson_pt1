public abstract class PaymentMethod {
    private NotificationChannel notificationChannel;
    private String paymentName;

    public String getPaymentName() {
        return paymentName;
    }

    public void setPaymentName(String paymentName) {
        this.paymentName = paymentName;
    }

    public NotificationChannel getNotificationChannel() {
        return notificationChannel;
    }

    public void setNotificationChannel(NotificationChannel notificationChannel) {
        this.notificationChannel = notificationChannel;
    }


    public void pay(){
        getNotificationChannel().notify(getPaymentName());
    };

    public PaymentMethod(NotificationChannel notificationChannel) {
        this.notificationChannel = notificationChannel;
    }
}
