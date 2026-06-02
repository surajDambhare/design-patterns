package DesignPatterns.BehavioralDesignPattern.StrategyPattern;

interface PaymentStrategy{
    void processPayment();
}

class UPI implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment VIA UPI");
    }
}

class CreditCard implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment VIA Credit Card");
    }
}

class DebitCard implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment VIA Debit Card");
    }
}

class PaymentServiceII{
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(){
        paymentStrategy.processPayment();
    }
}
public class WithStrategyPattern {

    public static void main(String[] args) {
        PaymentServiceII paymentServiceII = new PaymentServiceII();
        paymentServiceII.setPaymentStrategy(new CreditCard());
        paymentServiceII.setPaymentStrategy(new UPI());
        paymentServiceII.pay();

    }
}
