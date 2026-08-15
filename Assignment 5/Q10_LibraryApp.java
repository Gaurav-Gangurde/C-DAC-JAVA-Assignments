import java.util.ArrayList;
import java.util.List;

class Author {
    private String name;

    public Author(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Book {
    private String title;
    private Author author; // Aggregation (Book HAS-A Author)

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() { 
        return title; 
    }
    
    public Author getAuthor() { 
        return author; 
    }
}

class Library {
    private List<Book> books; // Aggregation (Library HAS-A collection of Books)

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: '" + book.getTitle() + "' by " + book.getAuthor().getName());
    }

    public void displayBooks() {
        System.out.println("\n--- Library Collection ---");
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
        } else {
            for (Book book : books) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor().getName());
            }
        }
    }
}

public class Q10_LibraryApp {
    public static void main(String[] args) {
        // Create authors
        Author author1 = new Author("J.K. Rowling");
        Author author2 = new Author("George R.R. Martin");
        Author author3 = new Author("J.R.R. Tolkien");

        // Create books (Aggregating Author objects)
        Book book1 = new Book("Harry Potter and the Sorcerer's Stone", author1);
        Book book2 = new Book("A Game of Thrones", author2);
        Book book3 = new Book("The Hobbit", author3);

        // Create Library and aggregate Books
        Library library = new Library();
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display the collection
        library.displayBooks();
    }
}
