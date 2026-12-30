package DesignInterviewProblem.ParkingSystem.Strategy.Payment;

import DesignInterviewProblem.ParkingSystem.Models.Ticket;

public class UPI implements  Payment{
    @Override
    public void pay(Ticket ticket, Double price) {
        System.out.println("Payment of " + price + " done using UPI for ticket: " + ticket.getTicketId());
    }
}
