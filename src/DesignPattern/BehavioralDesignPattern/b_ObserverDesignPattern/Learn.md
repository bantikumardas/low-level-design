## Observer Design Pattern

The Observer Design Pattern is a behavioral design pattern in which one object (called the Subject) maintains a list of dependent objects (called Observers) and automatically notifies them whenever its state changes.

In simple words:

When one object changes, all the objects interested in that change get notified automatically.

1. ****Real-life example**** : 
   Imagine you subscribe to a YouTube channel.
- YouTube Channel = Subject
- You = Observer
- Other subscribers = Observers
- New video uploaded = State change
- Notification sent to subscribers = Notify observers

When a new video is uploaded, the channel doesn't need to know what every subscriber does with the notification. It simply notifies all subscribers.

