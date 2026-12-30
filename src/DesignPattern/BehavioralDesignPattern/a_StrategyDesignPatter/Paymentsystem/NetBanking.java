package DesignPattern.BehavioralDesignPattern.a_StrategyDesignPatter.Paymentsystem;

public class NetBanking implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Net Banking payment.");
    }
}
