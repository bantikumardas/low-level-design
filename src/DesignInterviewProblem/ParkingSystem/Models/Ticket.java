package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentStatus;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private String floorNumber;
    private String sportNumber;
    private PaymentStatus paymentStatus=PaymentStatus.PENDING;

    public Ticket(Builder builder){
        this.ticketId=builder.ticketId;
        this.vehicle=builder.vehicle;
        this.entryTime=builder.entryTime;
        this.exitTime=builder.exitTime;
        this.floorNumber=builder.floorNumber;
        this.sportNumber=builder.sportNumber;
        this.paymentStatus=builder.paymentStatus;
    }


    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }


    public LocalDateTime getExitTime() {
        return exitTime;
    }


    public String getFloorNumber() {
        return floorNumber;
    }

    public String getSportNumber() {
        return sportNumber;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }


    public static class Builder{
        private String ticketId;
        private Vehicle vehicle;
        private LocalDateTime entryTime;
        private LocalDateTime exitTime;
        private String floorNumber;
        private String sportNumber;
        private PaymentStatus paymentStatus=PaymentStatus.PENDING;

        public  Builder ticketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }
        public   Builder vehicle(Vehicle vehicle) {
            this.vehicle = vehicle;
            return  this;
        }
        public Builder entryTime(LocalDateTime entryTime) {
            this.entryTime = entryTime;
            return  this;
        }
        public  Builder exitTime(LocalDateTime exitTime) {
            this.exitTime=exitTime;
            return  this;
        }
        public  Builder floorNumber(String floorNumber) {
            this.floorNumber = floorNumber;
            return   this;
        }
        public   Builder sportNumber(String sportNumber) {
            this.sportNumber = sportNumber;
            return   this;
        }
        public    Builder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus = paymentStatus;
            return   this;
        }
        public Ticket build() {
            return new Ticket(this);
        }
    }
}
