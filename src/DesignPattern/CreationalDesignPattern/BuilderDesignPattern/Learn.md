## Builder Design Pattern

The Builder Design Pattern is a creational design pattern used to construct complex objects step by step.

In simple words:

Instead of passing 10–15 parameters to a constructor, we create an object gradually by setting only the required properties.

Main purpose: Make object creation readable, flexible, and manageable, especially when a class has many optional fields.

***Real-life example: Loan application***
Imagine you are developing a lending application.

A loan application might contain:
- Customer name
- Loan amount
- Interest rate
- Tenure
- PAN number
- Aadhaar number
- Employment type
- Address
- Nominee details

Some fields are mandatory, while others are optional.

How would you create this object?

Approach 1: Using constructors (problem) : Suppose in an object there 50 attribute then we required a lots of constructor
```aiignore

class Loan {

    String customerName;
    double amount;
    double interestRate;
    int tenure;
    String pan;
    String address;

    Loan(String customerName, double amount,
         double interestRate, int tenure,
         String pan, String address) {

        this.customerName = customerName;
        this.amount = amount;
        this.interestRate = interestRate;
        this.tenure = tenure;
        this.pan = pan;
        this.address = address;
    }
    Loan(String customerName, double amount, double interestRate, int tenure){
        this.customerName = customerName;
        this.amount = amount;
        this.interestRate = interestRate;
        this.tenure = tenure;
    }
}

```