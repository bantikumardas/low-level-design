## State Design Pattern

The State Design Pattern is a behavioral design pattern that allows an object to change its behavior when its internal state changes.

In simple words, the same method can behave differently depending on the current state of an object.

***1. Real-life example — Loan Management System***
<br>
Suppose you are developing a lending platform like Avanti Finance.

A loan can have multiple states.
- INITIATED
- APPROVED
- CURRENT
- LATE
- NPA30
- NPA60
- CLOSED

Depending on the current state, the same operation can behave differently.

| Current State | disburse() | 	repay() |
|---------------|----------|------------|
| INITIATED     | 	Not allowed|  	Not allowed|
|CURRENT| 	Already disbursed| 	Accept payment|
| LATE| Already disbursed| 	Accept payment with applicable penalty|
|  CLOSED       | 	Not allowed     | Already closed      |


***Without State Design Pattern***
```aiignore
class Loan {
private String state = "INITIATED";

    public void approve() {
        if (state.equals("INITIATED")) {
            state = "APPROVED";
        } else {
            System.out.println("Approval not allowed");
        }
    }

    public void disburse() {
        if (state.equals("APPROVED")) {
            state = "CURRENT";
        } else {
            System.out.println("Disbursement not allowed");
        }
    }

    public void repay() {
        if (state.equals("CURRENT")) {
            System.out.println("Accept payment");
        } else if (state.equals("LATE")) {
            System.out.println("Accept payment with penalty");
        } else if (state.equals("CLOSED")) {
            System.out.println("Loan already closed");
        } else {
            System.out.println("Payment not allowed");
        }
    }
}
```

***Problems with this approach***
<br>
Imagine you have 25 states and 15 different operations.
- Too many if-else conditions.
- Adding a new state may require modifying multiple methods.
- Difficult to maintain and test.
- Business logic becomes tightly coupled.
- Can violate the Open/Closed Principle and Single Responsibility Principle.

***With State Design Pattern***
<br>
We create a separate class for each state and move the state-specific business logic into that class.
![Alt text](src/DesignPattern/BehavioralDesignPattern/StateDesignPattern/mermaid-diagram.png)
