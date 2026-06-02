package DesignPatterns.BehavioralDesignPattern.ObserverPattern;


import java.util.ArrayList;
import java.util.List;

//Observer interface
//void update(float temp)
interface Observer{
    void update(float temperature);
}

//Subject interface
//void detach(Obsever obs)
//void attach(Obsever obs)
//void notify()
interface Subject{
    void attach(Observer obs);
    void detach(Observer obs);
    void notifyObservers();
}

//WeatherStationIn implements Subject
// float temp;
// List<Observer> observers;
//void setTemperature(float temp)

class WeatherStationIn implements Subject{
    private float temperature;
    private List<Observer> observers;

    public WeatherStationIn(){
        observers = new ArrayList<>();
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void attach(Observer obs) {
        observers.add(obs);
    }

    @Override
    public void detach(Observer obs) {
        observers.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for(Observer observer : observers){
            observer.update(temperature);
        }
    }
}


//DisplayDevice implements Observer
class DisplayDeviceIn implements Observer{
    private String name;

    public DisplayDeviceIn(String name){
        this.name = name;
    }

    @Override
    public void update(float temperature) {
        System.out.println("Temp on " + name + " device is " + temperature);
    }
}
//Mobile implements Observer
class MobileDevice implements Observer{
    @Override
    public void update(float temp) {
        System.out.println("Temp on mobile is "+temp);
    }
}

public class WithObserverExample {

    public static void main(String[] args) {
        //Create a Publisher
        WeatherStationIn station = new WeatherStationIn();

        //Create subscribers
        DisplayDeviceIn device = new DisplayDeviceIn("Laptop");
       MobileDevice mobileDevice = new MobileDevice();

       //attach
       station.attach(device);
       station.attach(mobileDevice);

       //setTemperature
       station.setTemperature(37);

       //detach
       station.detach(device);

       //setTemperature
       station.setTemperature(39);
    }
}
