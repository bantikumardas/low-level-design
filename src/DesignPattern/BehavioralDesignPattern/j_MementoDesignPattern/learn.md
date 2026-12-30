## Memento Design Pattern

The Memento Design Pattern is a behavioral design pattern that allows an object to save its current state and restore it later without exposing its internal implementation.

It is mainly used to implement Undo, Redo, and Rollback functionality.

***1. Real-world example*** : 
   Suppose you are writing something in a text editor.

How does the editor remember its previous state?
<br>
It can create a snapshot (Memento) of its current state before every modification and store it in a stack.
