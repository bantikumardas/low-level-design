package DesignPattern.BehavioralDesignPattern.b_ObserverDesignPattern;

public class Main {
    public static void main(String[] args){
        YouTubeChannel yt=new YouTubeChannel();
        Observer o1=new EmailObserver();
        Observer o2=new EmailObserver();
        Observer o3=new SMSObserver();
        yt.subscribe(o1);
        yt.subscribe(o2);
        yt.subscribe(o3);

        yt.uploadVideo("LLD Lecture");
    }
}
