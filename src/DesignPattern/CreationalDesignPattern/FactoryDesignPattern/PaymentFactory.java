package DesignPattern.CreationalDesignPattern.FactoryDesignPattern;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentMode;

public class PaymentFactory {
    private PaymentFactory() {
    }
    public static Payment getPaymentMethod(PaymentMode mode) {
        if (mode == null) {
            return null;
        }
        if (mode== PaymentMode.CARD) {
            return new CreditCardPayment();
        } else if (mode==PaymentMode.UPI) {
            return new NetBanking();
        } else if (mode==PaymentMode.CASH) {
            return new UpiPayment();
        }
        System.out.println("Invalid payment mode: " + mode);
        return null;
    }
}
