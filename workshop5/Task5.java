package workshop5;
import java.util.ArrayList;
class Book {
    String title;
    Book(String title) {
        this.title = title;
    }
    void display() {
        System.out.println("Book: " + title);
    }
}
class Library {
    ArrayList<Book> books;
    Library(ArrayList<Book> books) {
        this.books = books;
    }
    void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }
}
public class Task5 {
    public static void main(String[] args) {
        Book b1 = new Book("Java");
        Book b2 = new Book("Python");

        ArrayList<Book> bookList = new ArrayList<>();

        bookList.add(b1);
        bookList.add(b2);

        Library library = new Library(bookList);

        library.displayBooks();

        library = null;

        System.out.println("After removing Library:");

        b1.display();
        b2.display();
    }
}