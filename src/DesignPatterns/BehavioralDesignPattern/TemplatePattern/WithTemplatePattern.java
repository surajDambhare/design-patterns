package DesignPatterns.BehavioralDesignPattern.TemplatePattern;
//Will Create Abstract with Common method and abstract method
abstract class DataParser{

    //Template Method Define the steps of the algorithm
    public final void parse(){
        openFile();
        parseData();
        closeFile();
    }

    protected void openFile(){
        System.out.println("Opening File");
    }

    protected void closeFile(){
        System.out.println("Closing File");
    }

    abstract protected void parseData();
}

class CSVParserII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV Data");
    }

}

class JSONParserII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV Data");
    }

}
public class WithTemplatePattern {

    public static void main(String[] args) {
         DataParser jsonParser = new JSONParserII();
         DataParser csvParser = new CSVParserII();
         jsonParser.parse();
         csvParser.parse();
    }
}
