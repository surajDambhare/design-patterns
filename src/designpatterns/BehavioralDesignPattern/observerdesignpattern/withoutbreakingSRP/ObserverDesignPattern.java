package DesignPatterns.BehavioralDesignPattern.observerdesignpattern.withoutbreakingSRP;

import java.util.ArrayList;
import java.util.List;

interface ISubscriber{
    void update();
}

class IChannel{
    //We make the list final to ensure the reference never changes,
    //keeping the object stable, predictable, and safe — while still allowing us to modify the contents.
    //subscribers = new ArrayList<>(); // ❌ Not allowed
    //subscribers.add(x);              // ✅ Allowed
    //subscribers.remove(y);           // ✅ Allowed
    private final List<ISubscriber> subscribers = new ArrayList<>();

    public void subscribe(ISubscriber subscriber) {
        if(!subscribers.contains(subscriber)){
            subscribers.add(subscriber);
        }
    }


    public void unsubscribe(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }


    public void notifySubscribers() {
        for(ISubscriber subscriber : subscribers){
            subscriber.update();
        }
    }

}

class Channel extends IChannel{
    private String latestVideo;
    private String name;

    public Channel(String name){
        this.name = name;
    }

    public void uploadVideo(String title){
        latestVideo = title;
        System.out.println("\n" + name + "Uploaded" + title + "\n");
        notifySubscribers();
    }

    public String getVideoData(){
        return "\n Checkout our new Video : " + latestVideo + " \n";
    }
}

class Subscriber implements ISubscriber{
    private String name;
    private Channel channel;

    public Subscriber(String name, Channel channel){
        this.name = name;
        this.channel = channel;
    }


    @Override
    public void update() {
        System.out.println("Hey " + name + ", " + channel.getVideoData());
    }
}
public class ObserverDesignPattern {

    public static void main(String[] args) {
        Channel channel = new Channel("Coder's Hub");

        Subscriber subscriber1 = new Subscriber("Suraj", channel);
        Subscriber subscriber2 = new Subscriber("Aniket", channel);

        channel.subscribe(subscriber1);
        channel.subscribe(subscriber2);

        channel.uploadVideo("Observer Design Pattern");

        channel.unsubscribe(subscriber2);

        channel.uploadVideo("Decorator Design Pattern");


    }
}
