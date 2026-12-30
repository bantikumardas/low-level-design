package DesignInterviewProblem.ParkingSystem.Strategy.Pricing;

import DesignInterviewProblem.ParkingSystem.Models.Vehicle;

import java.time.LocalDateTime;

public class EventBasedPricing implements PricingStrategy{

    @Override
    public Double calculateFare(Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime) {
        return switch (vehicle.getVehicleType()){
            case CAR -> 200.0;
            case  TRUCK -> 400.0;
            case  BUS -> 300.0;
            case BIKE ->  100.0;
        };
    }
}
