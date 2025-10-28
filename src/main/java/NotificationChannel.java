public abstract class NotificationChannel {
    private String notificationType;
    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public void notify(String paymentName){
        IO.println(paymentName+":"+notificationType);
    }

}
