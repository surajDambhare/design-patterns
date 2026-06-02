package DesignPatterns.CreationalDesignPattern.BuilderPattern.solution;

public class WithBuilderPattern {

    public static void main(String[] args) {
       House house = new House.HouseBuilder("Concrete", "Wooden", "Tiles")
               .setGarage(true)
               .setGarden(true)
               .setSwimmingPool(true)
               .build();

        System.out.println(house);
    }
}
