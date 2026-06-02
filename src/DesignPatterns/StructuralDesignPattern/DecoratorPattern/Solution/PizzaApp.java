package DesignPatterns.StructuralDesignPattern.DecoratorPattern.Solution;

public class PizzaApp {

    public static void main(String[] args) {

        //Basic Pizza
        Pizza pizza = new BasicPizza();

        //Add Cheese
        pizza = new CheeseDecorator(pizza);

        //Add Mushroom
        pizza = new MushroomDecorator(pizza);

        //Add Olive
        pizza = new OliveDecorator(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());



    }
}
