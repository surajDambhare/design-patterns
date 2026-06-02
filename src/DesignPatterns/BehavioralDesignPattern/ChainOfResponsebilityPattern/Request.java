package DesignPatterns.BehavioralDesignPattern.ChainOfResponsebilityPattern;

public class Request {
    private String type;
    private String description;
    private int priority;

    public Request(String type, String description, int priority){
        this.priority = priority;
        this.type = type;
        this.description = description;
    }

    public String getType(){
        return type;
    }

    public String getDescription(){
        return description;
    }

    public int getPriority(){
        return priority;
    }
}
