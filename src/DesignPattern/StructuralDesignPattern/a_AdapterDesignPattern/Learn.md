## Adapter Design Pattern

The Adapter Design Pattern is a Structural Design Pattern that allows two classes with incompatible interfaces to work together without modifying their existing source code.

It acts as a bridge between two incompatible interfaces.

***1. Real-life example :***
   Suppose you have a laptop with a USB Type-C port, but your pen drive uses USB Type-A.

You cannot directly connect them. You need an adapter that converts Type-C to Type-A.

![img.png](img.png)

Neither the laptop nor the pen drive needs modification.

***2. Real-world software example***

Suppose you are working on a lending platform like Avanti Finance, where customers can repay their EMI through different payment gateways.

Currently, your application supports Razorpay. Now your company wants to integrate Paytm and PhonePe.

However, each payment gateway has different methods.

| Payment Gateway | Method |
|---|---|
| Razorpay | `makePayment(amount)` |
| Paytm | `sendMoney(amount)` |
| PhonePe | `transferMoney(amount)` |

These are illustrative SDK methods.

Your application expects a common method called pay(amount).

How can you achieve this without modifying third-party SDKs or your existing business logic?

Use the Adapter Design Pattern.

![img_1.png](img_1.png)

| Component | Responsibility | Our example |
|---|---|---|
| Client | Uses the expected interface | `EMICollectionService` |
| Target | Interface expected by the client | `PaymentGateway` |
| Adaptee | Existing incompatible class | `Razorpay`, `Paytm`, `PhonePe` |
| Adapter | Converts the expected interface into the existing interface | `PaytmAdapter`, etc. |

The Adapter Design Pattern is a structural design pattern that converts the interface of an existing class into another interface expected by the client, allowing incompatible classes to collaborate without modifying their existing implementations.