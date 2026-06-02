package DesignPatterns.BehavioralDesignPattern.MementoPattern;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker careTaker = new CareTaker();

        editor.setContent("A");
        careTaker.saveState(editor);  //history - A

        editor.setContent("B");
        careTaker.saveState(editor); //history - A B

       careTaker.undo(editor); //history A

        editor.setContent("C");
        careTaker.saveState(editor);  //history - A B C

        careTaker.undo(editor); //history - A B

        System.out.println(editor.getContent());

    }
}
