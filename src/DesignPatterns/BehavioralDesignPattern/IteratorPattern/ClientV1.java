package DesignPatterns.BehavioralDesignPattern.IteratorPattern;

public class ClientV1 {

    public static void main(String[] args) {
        BookCollectionV1 bookCollectionV1 = new BookCollectionV1();
        bookCollectionV1.addBook(new Book("C++ Book"));
        bookCollectionV1.addBook(new Book("Java Book"));
        bookCollectionV1.addBook(new Book("Python Book"));

        for(int i = 0; i < bookCollectionV1.getBooks().size(); i++){
            System.out.println(bookCollectionV1.getBooks().get(i));
        }

    }
}
