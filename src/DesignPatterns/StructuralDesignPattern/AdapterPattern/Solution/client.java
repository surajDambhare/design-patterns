package DesignPatterns.StructuralDesignPattern.AdapterPattern.Solution;

public class client {

    public static void main(String[] args) {
        //Legacy Code: Email Notification Service
        NotificationService emailService = new EmailNotificationService();
        emailService.send("suraj@example.com", "Order Confirmation", "Your order has been sucessfully delivered.");

        //If we introduced new emailService having update version data so this code will not work,
        //this problem will resolve by adapter pattern
        //we want to use third party library email service to send the email this code will break that's why here will use adapter pattern

        //New Third Party Email Notification Service Using Adapter Pattern
        NotificationService sendGridEmailService = new SendGridAdapter(new SendGridService());
        sendGridEmailService.send("suraj@example.com", "Order Confirmation", "Your order has been sucessfully delivered.");



    }
}
