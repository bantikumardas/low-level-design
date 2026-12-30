package DesignPattern.BehavioralDesignPattern.e_MediatorDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements  Mediator{
    List<User> users = new ArrayList<>();

    @Override
    public void sendMessage(String message, User user) {
        for(User subscriber :users){
            if(!subscriber.equals(user)){
                subscriber.receive(message);
            }
        }
    }

    @Override
    public void register(User user) {
        users.add(user);
    }
}
