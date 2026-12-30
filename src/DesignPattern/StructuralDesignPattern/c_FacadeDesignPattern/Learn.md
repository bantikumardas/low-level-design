## Facade Design Pattern

The Facade Design Pattern is a Structural Design Pattern that provides a simple, unified interface to a complex set of classes or subsystems.

It hides the internal complexity of a system from the client and makes the system easier to use.

1. ***Real-world example***
   Suppose you want to watch a movie in your home theatre.

You need to perform multiple operations.
- Turn on the TV.
- Turn on the speaker.
- Turn off the lights.
- Start the media player.
- Play the movie.
  Instead of performing all these operations manually, you press a single Watch Movie button on your remote.

That button acts as a Facade

2. ***Practical software example – Loan Disbursement***
   Consider a loan management system like the one you work on at Indihood.

Before disbursing a loan, the following operations are required.
1. Verify KYC.
2. Check credit score.
3. Verify bank account.
4. Transfer money.
5. Send notification.

***Without Facade Design Pattern***

```
class Main {
    public static void main(String[] args) {

        KYCService kyc = new KYCService();
        CreditService credit = new CreditService();
        BankService bank = new BankService();
        PaymentService payment = new PaymentService();
        NotificationService notification = new NotificationService();

        kyc.verify();
        credit.checkScore();
        bank.verifyAccount();
        payment.transferMoney();
        notification.sendMessage();
    }
}
```

Problems
- Client is tightly coupled with multiple classes.
- Client needs to know the execution order.
- Duplicate code if multiple clients perform the same operation.
- Changes in the process may require changes in multiple clients.
- Internal implementation details are exposed to the client.

3. With Facade Design Pattern

![img.png](img.png)


The Facade Design Pattern is a structural design pattern that provides a simplified, unified interface to a complex subsystem, reducing coupling between the client and subsystem classes while hiding internal implementation complexity.