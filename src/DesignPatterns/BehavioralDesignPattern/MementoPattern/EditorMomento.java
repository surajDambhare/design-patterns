package DesignPatterns.BehavioralDesignPattern.MementoPattern;
//Memento class : State save karna
public class EditorMomento {

    private String content;

    public EditorMomento(String content){
        this.content = content;
    }

    public String getSavedContent(){
        return content;
    }
}
