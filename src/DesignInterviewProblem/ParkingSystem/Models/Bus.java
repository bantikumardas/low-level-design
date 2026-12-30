package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;

public class Bus extends  Vehicle {
    public Bus(String vehicleNumber) {
        super(VehicleType.TRUCK, vehicleNumber);
    }
}
