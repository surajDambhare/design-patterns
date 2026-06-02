package DesignPatterns.StructuralDesignPattern.ProxyPattern.Solution;

public class RealImage implements Image {
   private String filename;

   public RealImage(String filename){
       this.filename = filename;
       loadImageFromDisk();       //Expensive Operation
   }

   private void loadImageFromDisk(){
       System.out.println("Loading Image From Disk : " + filename);
   }

    @Override
    public void display() {
        System.out.println("Displaying Image : " + filename);
    }
}
