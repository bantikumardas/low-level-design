# Strategy Design Pattern in Java

The **Strategy Design Pattern** is a behavioural design pattern that allows us to define multiple algorithms (strategies), encapsulate each one in a separate class, and make them interchangeable at runtime.

In simple words:

Instead of writing multiple `if-else` conditions to decide how something should work, we create separate classes for each behaviour and select the required behaviour dynamically.

****
**1. Real-life example: Payment system**

Suppose you are developing an e-commerce application.
Customers can pay using:
1. UPI
2. Credit Card
3. Net Banking

A simple implementation might look like this:
```
class PaymentService {

    public void pay(String type, double amount) {

        if (type.equals("UPI")) {
            System.out.println("Paying through UPI");

        } else if (type.equals("CARD")) {
            System.out.println("Paying through Card");

        } else if (type.equals("NETBANKING")) {
            System.out.println("Paying through Net Banking");
        }
    }
}
```

What is the problem with this approach?
1. Every time we introduce a new payment method, we modify the existing class.
2. Multiple if-else conditions make the code difficult to maintain.
3. It violates the Open-Closed Principle (OCP).

# Please fee here the code how this problem resolve using strategy design pattern
