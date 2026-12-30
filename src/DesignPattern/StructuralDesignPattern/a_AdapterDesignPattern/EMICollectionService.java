package DesignPattern.StructuralDesignPattern.a_AdapterDesignPattern;

public class EMICollectionService {
    private PaymentGateway paymentGateway;
    public EMICollectionService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void collectEmi(double amount) {
        paymentGateway.pay(amount);
    }

}
