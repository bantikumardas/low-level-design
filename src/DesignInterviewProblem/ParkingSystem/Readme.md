## Parking System
1. Design a parking system for a parking lot. The parking lot has three types of parking spaces: big, medium, and small. Each type of parking space has a fixed number of slots available.

Questions
1. Is this parking system only for one parking lot or multiple parking lots?
- Only one
2. What type of vechiles are supported by this parking system.
- Bike/Cycle-small, Car-medium, Truk/Bus -big
3. How the pricing is calculated?
- It's dynamic event based and time based but it's should extensible in future for other strategies
4. Should the system support multiple payment system?
- Yes, it should support multiple payment systems like cash, card, and mobile payments.
5. Is this parking system have multiple entry and exit points?
- Yes, it should support multiple entry and exit points for better traffic management.
6. How many floors does the parking lot have?
- The parking lot has multiple floors, and each floor can have a different number of parking spaces


ParkingSystem{
- List<Floor>
- PricingStrategies

}

Flor{
- List<Spot>
- floorNumber

}


Spot{
- spotNumber
- spotType
- isOccupied

}

Vehicle{
- number
- vehicleType

}

Ticket{
- id
- Vehicle
- entryTime
- exitTime
- price
- paymentMethod
}


