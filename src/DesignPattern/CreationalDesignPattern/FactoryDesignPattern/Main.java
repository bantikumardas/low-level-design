package DesignPattern.CreationalDesignPattern.FactoryDesignPattern;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentMode;

public class Main {
    public  static void main(String[] args) {
        Payment payment=PaymentFactory.getPaymentMethod(PaymentMode.UPI);
        payment.pay(500.0);
    }
}
