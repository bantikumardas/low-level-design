## Chain of Responsibility Design Pattern

The Chain of Responsibility (CoR) is a behavioral design pattern that allows a request to pass through a chain of handlers. Each handler decides whether to process the request, forward it to the next handler, or stop the chain.

It helps achieve loose coupling between the sender and receiver of a request.

***Example :***
Suppose an ATM contains three types of currency notes.

- ₹500
- ₹200
- ₹100
  
A customer wants to withdraw ₹2,800.

The ATM should dispense the maximum possible number of higher-denomination notes first.

![img.png](img.png)
