## Visitor Design Pattern

The Visitor Design Pattern is a behavioral design pattern that allows you to add new operations to existing classes without modifying those classes.

It separates the operation performed on an object from the object itself.

The Visitor Design Pattern is a behavioral design pattern that separates algorithms from the objects on which they operate. It uses double dispatch to execute operations based on both the concrete visitor and concrete element types, allowing new operations to be added without modifying existing element classes.

1. Real-world example
   Suppose you are developing a banking application that supports three types of accounts.
- Savings Account
- Current Account
- Fixed Deposit Account
  Initially, you need to implement interest calculation.

```aiignore
class SavingsAccount {
    public void calculateInterest() {
        System.out.println("Savings interest");
    }
}

class CurrentAccount {
    public void calculateInterest() {
        System.out.println("Current interest");
    }
}

class FixedDepositAccount {
    public void calculateInterest() {
        System.out.println("FD interest");
    }
}
```
Later, business requirements change, and you need to introduce more operations.
- Calculate tax
- Generate report
- Perform audit
- Calculate maintenance charges
- Perform risk analysis
  You would have to modify all three classes every time you introduce a new operation.

This creates problems with the Open/Closed Principle (OCP) and Single Responsibility Principle (SRP).

The Visitor pattern helps solve this problem.