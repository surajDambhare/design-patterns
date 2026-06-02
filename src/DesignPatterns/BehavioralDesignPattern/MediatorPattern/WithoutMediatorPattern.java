package DesignPatterns.BehavioralDesignPattern.MediatorPattern;

class User{
    private String name;

    public User(String name){
        this.name = name;
    }

    public void sendMessage(String msg, User recipient){
        System.out.println(this.name + " sending "+ msg + " to " + recipient.getName());
    }

    public String getName(){
        return name;
    }
}
public class WithoutMediatorPattern {

    public static void main(String[] args) {
        User suraj = new User("Suraj");
        User amit = new User("Amit");
        User vaibhav = new User("Vaibhav");

        suraj.sendMessage("Hello Everyone! " , amit);
        suraj.sendMessage("Hello Everyone!", vaibhav);
    }
}
