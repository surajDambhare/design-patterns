package DesignPatterns.StructuralDesignPattern.ProxyPattern.Problem;

public class Client {

    public static void main(String[] args) {

        //Here, the RealImage is loaded every time we create it,
        // which can be inefficient if the image is not always required.
        Image image1 = new RealImage("Dog.png");
        Image image2 = new RealImage("Cat.png");

        image1.display();
        image1.display();
    }
}
