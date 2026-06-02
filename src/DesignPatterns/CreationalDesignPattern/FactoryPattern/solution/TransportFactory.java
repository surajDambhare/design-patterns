package DesignPatterns.CreationalDesignPattern.FactoryPattern.solution;

public class TransportFactory {

    public static Transport createTransport(String type){
        switch (type.toLowerCase()){
            case "car":
                return new Car();
            case "train":
                return new Train();
            case "bus":
                return new Bus();
            default:
                throw new IllegalArgumentException("Unsupported transport type");
        }
    }
}
