package DesignPatterns.StructuralDesignPattern.AdapterPattern.Solution;

//Third Party Library
public class SendGridService {
    public void sendEmail(String recipient, String title, String content){
        System.out.println("Sending email via SendGridService to : " + recipient);
        System.out.println("Title : " + title);
        System.out.println("Content : " + content);
    }
}
