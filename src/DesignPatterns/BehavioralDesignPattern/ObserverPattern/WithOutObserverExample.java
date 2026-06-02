package DesignPatterns.BehavioralDesignPattern.ObserverPattern;

class DisplayDevice{
    public void showTemp(float temp){
        System.out.println("Current Temp : " + temp + " C");
    }
}

class WeatherStation{
    private float temperature;
    private DisplayDevice displayDevice;

    public WeatherStation(DisplayDevice device){
        this.displayDevice = device;
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyDevice();
    }

    public void notifyDevice(){
        displayDevice.showTemp(temperature);
    }
}
public class WithOutObserverExample {

    public static void main(String[] args) {

        DisplayDevice device = new DisplayDevice();
        WeatherStation station = new WeatherStation(device);

        //Tight Coupling Between WeatherStation and Devices.
        station.setTemperature(26);
        station.setTemperature(27);



    }
}
