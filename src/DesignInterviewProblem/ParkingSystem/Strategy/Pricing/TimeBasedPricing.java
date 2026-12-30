package DesignInterviewProblem.ParkingSystem.Strategy.Pricing;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;
import DesignInterviewProblem.ParkingSystem.Models.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeBasedPricing implements  PricingStrategy {
    @Override
    public Double calculateFare(Vehicle vehicle, LocalDateTime entryTime, LocalDateTime exitTime) {
        long durationInMinutes = Duration.between(entryTime, exitTime).toMinutes();
        //For four hour
        double rate=findRate(vehicle.getVehicleType());
        double hour=Math.ceil(durationInMinutes/60);
        if(hour<=4){
            return rate*4;
        }
        else{
            return rate*hour;
        }
    }

    private double findRate(VehicleType type){
        return switch (type){
            case CAR -> 20.0;
            case BIKE -> 10.0;
            case TRUCK -> 35.0;
            case BUS -> 30.0;
        };
    }
}
