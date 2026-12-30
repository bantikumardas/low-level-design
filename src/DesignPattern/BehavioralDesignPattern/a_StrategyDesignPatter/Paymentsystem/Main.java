package DesignPattern.BehavioralDesignPattern.a_StrategyDesignPatter.Paymentsystem;

public class Main {
    public  static void main(String[] args) {
        PaymentStrategy upi=new UpiPayment();
        PaymentService paymentService=new PaymentService(upi);
        paymentService.makePayment(100.0);
        PaymentStrategy netBanking=new NetBanking();
        paymentService=new PaymentService(netBanking);
        paymentService.makePayment(102.2);
    }
}
