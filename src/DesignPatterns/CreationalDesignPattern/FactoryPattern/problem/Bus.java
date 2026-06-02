package DesignPatterns.CreationalDesignPattern.FactoryPattern.problem;

public class Bus implements Transport{

    @Override
    public void deliver() {
        System.out.println("Deliver by Bus");
    }
}
