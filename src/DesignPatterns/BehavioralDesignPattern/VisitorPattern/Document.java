package DesignPatterns.BehavioralDesignPattern.VisitorPattern;

public interface Document {
    void accept(DocumentVisitor visitor);
}
