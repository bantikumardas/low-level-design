package DesignInterviewProblem.ParkingSystem.Models;


import DesignInterviewProblem.ParkingSystem.Enums.SpotType;

public class ParkingSpot {
    private String spotNumber;
    private SpotType spotType;
    private Boolean isOccupied;

    public  ParkingSpot(String spotNumber, SpotType spotType) {
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public boolean park(){
        if(!isOccupied){
            isOccupied = true;
            return true;
        }
        return false;
    }

    public  boolean unpark(){
        if(isOccupied){
            isOccupied = false;
            return  true;
        }
        return  false;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public void setSpotType(SpotType spotType) {
        this.spotType = spotType;
    }

    public Boolean getOccupied() {
        return isOccupied;
    }

    public void setOccupied(Boolean occupied) {
        isOccupied = occupied;
    }
}
