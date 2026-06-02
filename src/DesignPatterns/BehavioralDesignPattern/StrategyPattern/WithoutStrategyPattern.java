package DesignPatterns.BehavioralDesignPattern.StrategyPattern;

class PaymentService{
    public void processPayment(String str){
        if(str.equals("UPI")){
            System.out.println("Making payment via UPI");
        }
        else if(str.equals("Credit Card")){
            System.out.println("Making payment via Credit Card");
        }
        else if (str.equals("Debit Card")) {
            System.out.println("Making payment via Debit Card");
        }
        else{
            System.out.println("Unsupported Payment Method");
        }
    }
}
public class WithoutStrategyPattern {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        paymentService.processPayment("UPI ID");
    }
}
