package DesignPattern.CreationalDesignPattern.FactoryDesignPattern;

public class NetBanking implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Net Banking Payment");
    }
}
