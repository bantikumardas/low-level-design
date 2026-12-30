package DesignPattern.StructuralDesignPattern.a_AdapterDesignPattern;

public class RazorpayAdapter implements PaymentGateway{
    private Razorpay razorpay;

    public  RazorpayAdapter(Razorpay razorpay) {
        this.razorpay = razorpay;
    }

    @Override
    public void pay(double amount) {
        razorpay.makePayment(amount);
    }
}
