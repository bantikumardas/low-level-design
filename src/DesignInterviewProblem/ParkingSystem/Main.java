package DesignInterviewProblem.ParkingSystem;

import DesignInterviewProblem.ParkingSystem.Enums.SpotType;
import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;
import DesignInterviewProblem.ParkingSystem.Models.*;
import DesignInterviewProblem.ParkingSystem.Service.ParkingLot;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot =ParkingLot.getInstance();
        ParkingFloor f1=parkingLot.addFloor("F1");
        ParkingFloor f2=parkingLot.addFloor("F2");
        f1.addParkingSpot(new ParkingSpot("1", SpotType.SMALL));
        f1.addParkingSpot(new ParkingSpot("2", SpotType.SMALL));
        f1.addParkingSpot(new ParkingSpot("3", SpotType.MEDIUM));
        f1.addParkingSpot(new ParkingSpot("4", SpotType.MEDIUM));
        f1.addParkingSpot(new ParkingSpot("5", SpotType.LARGE));
        f2.addParkingSpot(new ParkingSpot("1", SpotType.SMALL));
        f2.addParkingSpot(new ParkingSpot("2", SpotType.SMALL));
        f2.addParkingSpot(new ParkingSpot("3", SpotType.MEDIUM));
        f2.addParkingSpot(new ParkingSpot("4", SpotType.MEDIUM));
        f2.addParkingSpot(new ParkingSpot("5", SpotType.MEDIUM));
        f2.addParkingSpot(new ParkingSpot("6", SpotType.LARGE));




        Vehicle v1 = new Bike("JH12GH7134");
        Vehicle v2 = new Bike("JH12GH7164");
        Vehicle v3 = new Bike("JH12GH7134");
        Vehicle v4 = new Car("JH12GH7139");
        Vehicle v5 = new Bike("JH12GH7034");


        parkingLot.parkVehicle(v1, LocalDateTime.parse("2026-12-29T20:30:45.123456"));
        parkingLot.parkVehicle(v2, LocalDateTime.parse("2026-12-29T20:30:45.123456"));
        parkingLot.parkVehicle(v2, LocalDateTime.parse("2026-12-29T20:30:45.123456"));
    }
}
