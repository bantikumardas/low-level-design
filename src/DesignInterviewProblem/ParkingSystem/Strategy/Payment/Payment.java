package DesignInterviewProblem.ParkingSystem.Strategy.Payment;

import DesignInterviewProblem.ParkingSystem.Models.Ticket;

public interface Payment {
    void pay(Ticket ticket, Double price);
}
