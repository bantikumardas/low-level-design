## Decorator Design Pattern

The Decorator Design Pattern is a Structural Design Pattern that allows us to dynamically add new functionality to an existing object without modifying its original class.

It uses composition over inheritance.

1. Real-world example
   Suppose you are designing a coffee ordering system like Starbucks.

| Item | Price |
|---|---:|
| Basic Coffee | ₹100 |
| Extra Milk | ₹20 |
| Extra Sugar | ₹10 |
| Chocolate | ₹30 |

Customers can order different combinations.
- Coffee
- Coffee + Milk
- Coffee + Sugar
- Coffee + Milk + Sugar
- Coffee + Milk + Sugar + Chocolate
- Coffee + Double Milk + Chocolate

2. Problem without Decorator Pattern
<br>
If we use inheritance, we might create classes like these.

```
class Coffee {}

class MilkCoffee extends Coffee {}

class SugarCoffee extends Coffee {}

class MilkSugarCoffee extends Coffee {}

class ChocolateCoffee extends Coffee {}

class MilkChocolateCoffee extends Coffee {}

class MilkSugarChocolateCoffee extends Coffee {}
```   

Problems
- Too many subclasses (class explosion).
- Difficult to maintain.
- Difficult to add new ingredients.
- Limited flexibility at runtime.
- With 10 optional ingredients, we could have 2¹⁰ = 1,024 combinations, even without repetitions.

Interview Answer:


The Decorator Design Pattern is a structural design pattern that dynamically adds responsibilities to an object by wrapping it inside another object implementing the same interface. It uses composition to provide a flexible alternative to subclassing.