package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;

public class Car extends  Vehicle {
    public Car(String vehicleNumber) {
        super(VehicleType.CAR, vehicleNumber);
    }
}
