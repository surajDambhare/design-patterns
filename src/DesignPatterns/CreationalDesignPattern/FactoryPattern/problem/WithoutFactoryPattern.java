package DesignPatterns.CreationalDesignPattern.FactoryPattern.problem;

public class WithoutFactoryPattern {

    public static void main(String[] args) {

        //Direct create objects
        Transport car = new Car();
        Transport train = new Train();
        //add a bus object
        Transport bus = new Bus();
    }
}
