package DesignInterviewProblem.ParkingSystem.Service;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentStatus;
import DesignInterviewProblem.ParkingSystem.Factory.PaymentStrategyFactory;
import DesignInterviewProblem.ParkingSystem.Models.Ticket;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.Payment;

public class PaymentProcessor {
    private final Payment payment;

    public PaymentProcessor(Payment payment) {
        this.payment = payment;
    }

    public boolean pay(Ticket ticket, double amount) {
        payment.pay(ticket, amount);
        return true;
    }
}
