# Day-08: LLD – Design a Parking Lot

A Java console application demonstrating a basic parking lot design.

## Features
- Park cars and bikes in separate slots
- Assign the first available compatible slot
- Prevent duplicate parking
- Remove vehicles and calculate fees
- Display slot status and parked vehicles

## Classes
- `Vehicle` (abstract), `Car`, `Bike`
- `ParkingSlot`
- `ParkingTicket`
- `ParkingLot`
- `Main`

## OOP concepts
Encapsulation, inheritance, abstraction and polymorphism.

## Run in VS Code terminal (Windows)
Open this folder in VS Code, then run:
```powershell
cd src
javac *.java
java Main
```
Requires JDK 17 or later (Java 21 is suitable).

## Fee rule
Car: Rs. 30 per started hour; Bike: Rs. 15 per started hour. Minimum charge is one hour.

This learning project stores data in memory; data resets when the application exits.
