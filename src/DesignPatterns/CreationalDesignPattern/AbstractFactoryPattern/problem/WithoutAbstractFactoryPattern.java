package DesignPatterns.CreationalDesignPattern.AbstractFactoryPattern.problem;

class WindowsButton{
    public void render(){
        System.out.println("Rendering windows button");
    }
}
class WindowsScrollBar{
    public void scroll(){
        System.out.println("Scrolling windows scrollbar");
    }
}

//Mac UI components
class MacOSButton{
    public void render(){
        System.out.println("Rendering MacOS button");
    }
}
class MacOSScrollBar{
    public void scroll(){
        System.out.println("Scorlling MacOS scrollbar");
    }
}

public class WithoutAbstractFactoryPattern {

    public static void main(String[] args) {
        WindowsButton button = new WindowsButton();
        WindowsScrollBar scrollBar = new WindowsScrollBar();
        button.render();
        scrollBar.scroll();
    }
}
