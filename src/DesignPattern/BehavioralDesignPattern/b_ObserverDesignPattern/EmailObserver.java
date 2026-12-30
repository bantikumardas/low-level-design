package DesignPattern.BehavioralDesignPattern.b_ObserverDesignPattern;

public class EmailObserver implements  Observer{
    @Override
    public void update(String message) {
        System.out.println("EmailObserver received message: " + message);
    }
}
