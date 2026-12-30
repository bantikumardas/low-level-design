## Factory Design Pattern

The Factory Design Pattern is a creational design pattern that provides **a separate method or class to create objects** instead of creating them directly using the new keyword throughout your application.

In simple words: You tell the factory what type of object you need, and the factory decides which class object to create and return.

1. **Real-life example**

   Suppose you are building a payment system that supports three payment methods:
- UPI
- Credit Card
- Net Banking
  All three methods perform payment, but their implementations are different.

Instead of creating objects everywhere using new, we create a PaymentFactory.


2. **Without Factory Pattern**

```
public class PaymentService {

    public void pay(String type) {

        if (type.equals("UPI")) {
            UpiPayment payment = new UpiPayment();
            payment.pay();

        } else if (type.equals("CARD")) {
            CardPayment payment = new CardPayment();
            payment.pay();

        } else if (type.equals("NET_BANKING")) {
            NetBankingPayment payment = new NetBankingPayment();
            payment.pay();
        }
    }
}

```


