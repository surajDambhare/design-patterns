package DesignPatterns.BehavioralDesignPattern.TemplatePattern;

//Here Duplicates Code is present and it is not following DRY Principle
class CSVParser{
    public void parse(){
        openFile();
        System.out.println("Parsing CSV Data");
        closeFile();
    }

    private void openFile(){
        System.out.println("Opening File");
    }

    private void closeFile(){
        System.out.println("Closing File");
    }
}

class JSONParser{
    public void parse(){
        openFile();
        System.out.println("Parsing JSON Data");
        closeFile();
    }

    private void openFile(){
        System.out.println("Opening File");
    }

    private void closeFile(){
        System.out.println("Closing File");
    }
}
public class WithoutTemplatePattern {

    public static void main(String[] args) {
       CSVParser csvParser = new CSVParser();
       csvParser.parse();
       JSONParser jsonParser = new JSONParser();
       jsonParser.parse();
    }
}
