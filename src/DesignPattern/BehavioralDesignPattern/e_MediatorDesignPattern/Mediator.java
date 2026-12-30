package DesignPattern.BehavioralDesignPattern.e_MediatorDesignPattern;

public interface Mediator {
    void sendMessage(String message, User user);
    void register(User user);
}
