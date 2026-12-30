package DesignPattern.BehavioralDesignPattern.e_MediatorDesignPattern;

abstract class User {
    protected  Mediator mediator;
    protected String name;
    public  User(Mediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }
    public abstract void  receive(String message);

    public void send(String message) {
        System.out.println(name + " sends: " + message);
        mediator.sendMessage(message, this);
    }
}
