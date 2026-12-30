package DesignPattern.BehavioralDesignPattern.e_MediatorDesignPattern;

public class Main {
    public static void main(String[] args) {
        Mediator mediator = new ChatRoom();
        User u1=new ChatUser(mediator, "Banti");
        User u2=new ChatUser(mediator, "Abhishek");
        User u3=new ChatUser(mediator, "Rahul");
        User u4=new ChatUser(mediator, "Shyam");

        mediator.register(u1);
        mediator.register(u2);
        mediator.register(u3);
        mediator.register(u4);

        u1.send("Hello Everyone");
    }
}
