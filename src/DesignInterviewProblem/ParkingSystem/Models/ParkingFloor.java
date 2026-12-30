package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.SpotType;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private String floorNumber;
    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    public  ParkingFloor(String floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public String getFloorNumber() {
        return floorNumber;
    }

    public ParkingSpot findSpot(SpotType spotType) {
        for (ParkingSpot parkingSpot : parkingSpots) {
            if(!parkingSpot.getOccupied() && parkingSpot.getSpotType() == spotType) {
                return parkingSpot;
            }
        }
        return null;
    }
}
