package DesignInterviewProblem.ParkingSystem.Factory;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentMode;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.CARD;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.CASH;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.Payment;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.UPI;
import DesignPattern.BehavioralDesignPattern.a_StrategyDesignPatter.Paymentsystem.PaymentStrategy;

import javax.smartcardio.Card;

public class PaymentStrategyFactory {
    public  static Payment createPaymentStrategy(PaymentMode mode){
            return switch (mode){
                case UPI ->  new UPI();
                case CARD ->   new CARD();
                case CASH -> new CASH();
            };
    }
}
