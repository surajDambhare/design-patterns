package DesignPatterns.CreationalDesignPattern.FactoryPattern.solution;

public class TransportService {
    public static void main(String[] args) {
        Transport vehicle = TransportFactory.createTransport("train");
        vehicle.deliver();
    }
}
