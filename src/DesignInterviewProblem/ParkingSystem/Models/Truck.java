package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;

public class Truck extends  Vehicle {
    public Truck(String vehicleNumber) {
        super(VehicleType.TRUCK, vehicleNumber);
    }
}
