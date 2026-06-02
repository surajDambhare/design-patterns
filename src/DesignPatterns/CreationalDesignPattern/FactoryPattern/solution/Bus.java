package DesignPatterns.CreationalDesignPattern.FactoryPattern.solution;

public class Bus implements Transport {

    @Override
    public void deliver() {
        System.out.println("Deliver by Bus");
    }
}
