package DesignPatterns.CreationalDesignPattern.factorydesignpatttern.simplemethod;

//Simple Method:
//A Factory Class that decides which concrete class to instantiate

interface Burger{
    void prepare();
}

class BasicBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Basic Burger with bun, patty and ketchup....");
    }
}

class StandardBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Standard Burger with bun, patty, ketchup and lettuce....!");
    }
}

class PremiumBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Premium Burger with bun, patty, ketchup, lettuce and secret sauces....!");
    }
}


//Factory Class
class BurgerFactory{
    public Burger createBurger(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicBurger();
        }else if(type.equalsIgnoreCase("standard")){
            return new StandardBurger();
        }else if(type.equalsIgnoreCase("premium")){
            return new PremiumBurger();
        }else{
            System.out.println("Invalid type of Burger...!");
            return null;
        }
    }
}
public class SimpleMethod {

    public static void main(String[] args) {
         String type = "basic";

         BurgerFactory myBurgerFactory = new BurgerFactory();
        Burger burger = myBurgerFactory.createBurger(type);

        if(burger != null){
             burger.prepare();
         }
    }

}
