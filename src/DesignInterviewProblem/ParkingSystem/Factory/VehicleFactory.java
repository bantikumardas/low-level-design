package DesignInterviewProblem.ParkingSystem.Factory;

import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;
import DesignInterviewProblem.ParkingSystem.Models.*;

public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType vehicleType, String number){
        return switch (vehicleType){
            case CAR -> new Car(number);
            case BIKE -> new Bike(number);
            case TRUCK ->  new Truck(number);
            case BUS ->  new Bus(number);
        };
    }
}
