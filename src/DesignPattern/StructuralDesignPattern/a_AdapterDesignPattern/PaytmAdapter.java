package DesignPattern.StructuralDesignPattern.a_AdapterDesignPattern;

public class PaytmAdapter implements PaymentGateway{
    private Paytm paytm;
    public PaytmAdapter(Paytm paytm) {
        this.paytm = paytm;
    }
    @Override
    public void pay(double amount) {
        paytm.sendMoney(amount);
    }
}
