package DesignPatterns.BehavioralDesignPattern.CommandPattern;

interface Command{
    void execute();
}

class BoldCommand implements Command{
    private TextEditorII editorII;

    public BoldCommand(TextEditorII editorII){
        this.editorII = editorII;
    }

    @Override
    public void execute() {
        editorII.boldText();
    }
}

class ChangeColorCommand implements Command{
    private TextEditorII editorII;

    public ChangeColorCommand(TextEditorII editorII){
        this.editorII = editorII;
    }

    @Override
    public void execute() {
        editorII.changeColor();
    }
}

class Button{
    private Command command;

    public void setCommand(Command command){
        this.command = command;
    }

    public void click(){
        command.execute();
    }
}
class TextEditorII{
    public void boldText(){
        System.out.println("Text has been bolded.");
    }

    public void italicizeText(){
        System.out.println("Text has been italicized");
    }

    public void underlineText(){
        System.out.println("Text has been underlined.");
    }

    public void changeColor(){
        System.out.println("Text Color has been Changed.");
    }
}
public class WithCommandPattern {

    public static void main(String[] args) {
        TextEditorII editorII = new TextEditorII();
        Button button = new Button();
        button.setCommand(new BoldCommand(editorII));
        button.click();
        button.setCommand(new ChangeColorCommand(editorII));
        button.click();
    }
}
