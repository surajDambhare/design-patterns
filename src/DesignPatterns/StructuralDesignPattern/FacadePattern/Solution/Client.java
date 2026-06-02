package DesignPatterns.StructuralDesignPattern.FacadePattern.Solution;

public class Client {

    public static void main(String[] args) {
        // Client code interacting with API Gateway (Facade)
        APIGatway apiGateway = new APIGatway();
        //Task
        System.out.println(apiGateway.getFullOrderDetails("123","456","789"));

    }
}
