package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;

public class Bike extends  Vehicle {
    public Bike(String number){
        super(VehicleType.BIKE, number);
    }
}
