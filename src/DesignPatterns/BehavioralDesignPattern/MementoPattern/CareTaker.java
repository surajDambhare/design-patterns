package DesignPatterns.BehavioralDesignPattern.MementoPattern;

import java.util.Stack;

public class CareTaker {

    private Stack<EditorMomento> history = new Stack<>();

    public void saveState(TextEditor textEditor){
        history.push(textEditor.save());
    }

    public void undo(TextEditor editor){
        if(!history.empty()) {
            history.pop();
            editor.restore(history.peek());
        }

    }
}
