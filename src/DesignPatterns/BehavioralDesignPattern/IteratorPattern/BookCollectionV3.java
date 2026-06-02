package DesignPatterns.BehavioralDesignPattern.IteratorPattern;



import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class BookCollectionV3 implements Iterable<Book> {

    private Set<Book> books = new TreeSet<>();


    public void addBook(Book book){
        books.add(book);
    }

    public void removeBook(Book book){
        books.remove(book);
    }

    @Override
    public Iterator<Book> iterator() {
        return books.iterator();
    }
}
