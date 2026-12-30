package DesignInterviewProblem.ParkingSystem.Strategy.Pricing;

import DesignInterviewProblem.ParkingSystem.Models.Vehicle;

import java.time.LocalDateTime;

public interface PricingStrategy {
    Double calculateFare(Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime);
}
