package DesignInterviewProblem.ParkingSystem.Service;

import DesignInterviewProblem.ParkingSystem.Enums.PaymentMode;
import DesignInterviewProblem.ParkingSystem.Enums.SpotType;
import DesignInterviewProblem.ParkingSystem.Enums.VehicleType;
import DesignInterviewProblem.ParkingSystem.Factory.PaymentStrategyFactory;
import DesignInterviewProblem.ParkingSystem.Factory.PricingStrategyFactory;
import DesignInterviewProblem.ParkingSystem.Models.ParkingFloor;
import DesignInterviewProblem.ParkingSystem.Models.ParkingSpot;
import DesignInterviewProblem.ParkingSystem.Models.Ticket;
import DesignInterviewProblem.ParkingSystem.Models.Vehicle;
import DesignInterviewProblem.ParkingSystem.Strategy.Payment.Payment;
import DesignInterviewProblem.ParkingSystem.Strategy.Pricing.PricingStrategy;
import DesignPattern.CreationalDesignPattern.FactoryDesignPattern.PaymentFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.List;
import java.util.UUID;

public class ParkingLot {
    private static volatile ParkingLot parkingLot;
    private List<ParkingFloor> parkingFloors = new ArrayList<>();
    private PricingStrategy pricingStrategy;
    private Map<String, Ticket> activeTicket=new HashMap<>();

    private ParkingLot(PricingStrategy pricingStrategy) {}

    public  static ParkingLot getInstance(){
        if(parkingLot == null){
            synchronized (ParkingLot.class){
                if(parkingLot == null){
                    parkingLot = new ParkingLot(PricingStrategyFactory.createPricingStrategy("TIME_BASED"));
                }
            }
        }
        return parkingLot;
    }

    public ParkingFloor addFloor(String number){
        parkingFloors.add(new ParkingFloor(number));

        return  parkingFloors.get(parkingFloors.size()-1);
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime){
        SpotType spotType = switch (vehicle.getVehicleType()){
            case CAR -> SpotType.MEDIUM;
            case BIKE -> SpotType.SMALL;
            case TRUCK -> SpotType.LARGE;
            case  BUS -> SpotType.LARGE;
        };
        for(ParkingFloor floor : parkingFloors){
            ParkingSpot spot=floor.findSpot(spotType);
            if(spot!=null){
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket=new Ticket.Builder().ticketId(ticketId)
                        .entryTime(entryTime)
                        .floorNumber(floor.getFloorNumber())
                        .sportNumber(spot.getSpotNumber())
                        .vehicle(vehicle).build();

                activeTicket.put(ticketId, ticket);
                System.out.println("Vehicle parked. Ticket: " + ticketId);
                return  ticket;
            }
        }
        System.out.println("No spot available for vehicle type: " + vehicle.getVehicleType());
        return null;
    }

    public void unparkVehicle(String ticketId, LocalDateTime exitTime, PaymentMode paymentMode){
        Ticket ticket=activeTicket.get(ticketId);
        if(ticket!=null){
            System.out.println("Invalid Ticket: " + ticketId);
            return;
        }
        double fee=pricingStrategy.calculateFare(ticket.getVehicle(), ticket.getEntryTime(), exitTime);
        Payment payment= PaymentStrategyFactory.createPaymentStrategy(paymentMode);
        PaymentProcessor paymentProcessor=new PaymentProcessor(payment);
        boolean paid=paymentProcessor.pay(ticket, fee);
        if (!paid) {
            System.out.println("Vehicle cannot exit. Payment unsuccessful.");
            return;
        }

        activeTicket.remove(ticketId);
        //need to vacate spot

        System.out.println("Vehicle exited. Fee charged: ₹" + fee);

    }

    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }
}
