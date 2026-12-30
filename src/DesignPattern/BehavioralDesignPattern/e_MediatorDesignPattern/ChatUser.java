package DesignPattern.BehavioralDesignPattern.e_MediatorDesignPattern;

public class ChatUser extends  User{

    public ChatUser(Mediator mediator, String name) {
        super(mediator, name);
    }
    @Override
    public void receive(String message) {
        System.out.println(name + " receives: " + message);
    }
}
