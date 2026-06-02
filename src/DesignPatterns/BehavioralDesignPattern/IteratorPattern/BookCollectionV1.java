package DesignPatterns.BehavioralDesignPattern.IteratorPattern;

import java.util.ArrayList;
import java.util.List;

public class BookCollectionV1 {
   private List<Book> books = new ArrayList<>();

   public void addBook(Book book){
       books.add(book);
   }

   public void removeBook(Book book){
       books.remove(book);
   }

   public List<Book> getBooks(){
       return books;
   }
}

