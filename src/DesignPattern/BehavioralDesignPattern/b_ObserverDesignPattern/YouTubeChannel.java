package DesignPattern.BehavioralDesignPattern.b_ObserverDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel {
    private List<Observer> observers=new ArrayList<>();
    public void subscribe(Observer observer){
        observers.add(observer);
    }
    public  void unsubscribe(Observer observer){
        observers.remove(observer);
    }
    public void uploadVideo(String name){
        System.out.println("Video uploaded: " + name);
        notifyObserver(name);
    }
    public void notifyObserver(String message){
        for(Observer observer:observers){
            observer.update(message);
        }
    }
}
