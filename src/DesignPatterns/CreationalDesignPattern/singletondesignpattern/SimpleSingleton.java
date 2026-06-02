package DesignPatterns.CreationalDesignPattern.singletondesignpattern;


//If we have multithreading supported application then this code will break
//if Multiple (Two) thread access at the same then it will create the two object of this class. Hence it will break the singleton design pattern

public class SimpleSingleton {
    private static SimpleSingleton instance = null;

    private SimpleSingleton(){
        System.out.println("Singleton Constructor Called...!");
    }

    public static SimpleSingleton getInstance(){
        if(instance == null){
            instance = new SimpleSingleton();
        }
        return instance;
    }
    public static void main(String[] args) {
      SimpleSingleton s1 = SimpleSingleton.getInstance();
      SimpleSingleton s2 = SimpleSingleton.getInstance();

        System.out.println(s1 == s2);
    }
}
