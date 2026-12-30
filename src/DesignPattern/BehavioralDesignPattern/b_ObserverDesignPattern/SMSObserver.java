package DesignPattern.BehavioralDesignPattern.b_ObserverDesignPattern;

public class SMSObserver implements Observer{
    @Override
    public void update(String message) {
        System.out.println("SMSObserver received message: " + message);
    }
}
