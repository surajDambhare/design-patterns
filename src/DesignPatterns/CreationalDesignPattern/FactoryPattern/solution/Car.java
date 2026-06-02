package DesignPatterns.CreationalDesignPattern.FactoryPattern.solution;

public class Car implements Transport {

    @Override
    public void deliver() {
        System.out.println("Deliver by car");
    }

}
