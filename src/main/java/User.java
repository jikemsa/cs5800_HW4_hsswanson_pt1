public class User {
    private PaymentMethod paymentMethod;





    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public User(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void mayPayment(){
        paymentMethod.pay();
    }

}
