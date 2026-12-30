## Mediator Design Pattern

The Mediator Design Pattern is a behavioral design pattern that reduces direct communication between multiple objects by introducing a central object called a Mediator.

Instead of objects communicating with each other directly, they communicate through the mediator.

***1. Real-world example :*** Think about an Air Traffic Control (ATC) system.

Imagine multiple airplanes approaching an airport.
- Plane A needs permission to land.
- Plane B wants to take off.
- Plane C needs to change its route.
  Should every airplane communicate directly with every other airplane? No.

Instead, all airplanes communicate with Air Traffic Control (ATC).

ATC coordinates their actions and prevents conflicts.

Here:
- Airplanes = Colleague objects
- ATC = Mediator
- Communication happens through ATC.

***2. Without Mediator vs With Mediator***

Without Mediator
<br>
Every object communicates directly with other objects.

<span style="color:red">Tightly coupled</span>
![Alt text](src/DesignPattern/BehavioralDesignPattern/MediatorDesignPattern/download.svg)

With Mediator
<br>
All objects communicate through a central mediator.

<span style="color:green">Loosely coupled</span>

![Alt text](src/DesignPattern/BehavioralDesignPattern/MediatorDesignPattern/download_lose.svg)