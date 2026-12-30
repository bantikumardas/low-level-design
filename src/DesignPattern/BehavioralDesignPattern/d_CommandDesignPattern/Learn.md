## Command Design Pattern

The Command Design Pattern is a behavioral design pattern that encapsulates a request as an object.

In simple words, instead of calling a method directly, we create an object that represents the action we want to perform.

This separates:
- Sender (Invoker): Who triggers the action.
- Command: Represents what action needs to be performed.
- Receiver: The actual object that performs the action.

***1. Real-life example: Remote Control :***
Imagine a TV remote control.
- You press the Power button.
- The remote doesn't know how the TV internally works.
- It simply sends a command to turn the TV ON or OFF.
- The TV performs the actual operation.

2. Real-world applications

Command Pattern is useful in many software applications.

- Banking	Transfer money, deposit, withdraw
- Text editor	Copy, paste, undo, redo
- E-commerce	Place order, cancel order, refund
- Smart home	Turn lights ON/OFF, lock doors
- Task scheduling	Execute, retry, cancel jobs