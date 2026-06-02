package DesignPatterns.CreationalDesignPattern.FactoryPattern.solution;

public class Train implements Transport {

    @Override
    public void deliver() {
        System.out.println("Deliver by Train");
    }
}
