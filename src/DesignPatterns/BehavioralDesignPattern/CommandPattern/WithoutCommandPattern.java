package DesignPatterns.BehavioralDesignPattern.CommandPattern;

class TextEditor{
    public void boldText(){
        System.out.println("Text has been bolded.");
    }

    public void italicizeText(){
        System.out.println("Text has been italicized");
    }

    public void underlineText(){
        System.out.println("Text has been underlined.");
    }
}

class BoldButton{
    private TextEditor editor;

    public BoldButton(TextEditor editor){
        this.editor = editor;
    }

    public void click(){
        editor.boldText();
    }
}

class ItalicizeButton{
    private TextEditor editor;

    public ItalicizeButton(TextEditor editor){
        this.editor = editor;
    }

    public void click(){
        editor.italicizeText();
    }
}
public class WithoutCommandPattern {

    public static void main(String[] args) {
              TextEditor textEditor = new TextEditor();
              BoldButton boldButton = new BoldButton(textEditor);
              ItalicizeButton italicizeButton = new ItalicizeButton(textEditor);

              boldButton.click();
              italicizeButton.click();
    }
}
