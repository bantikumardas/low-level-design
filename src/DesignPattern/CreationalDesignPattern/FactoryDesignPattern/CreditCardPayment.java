package DesignPattern.CreationalDesignPattern.FactoryDesignPattern;

public class CreditCardPayment implements  Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card Payment");
    }
}
