package DesignInterviewProblem.ParkingSystem.Strategy.Payment;

import DesignInterviewProblem.ParkingSystem.Models.Ticket;

public class CASH implements  Payment {
    @Override
    public void pay(Ticket ticket, Double price) {
        System.out.println("Payment of " + price + " done using CASH for ticket: " + ticket.getTicketId());
    }
}
