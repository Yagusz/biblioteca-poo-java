import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private List<Book> borrowedBooks;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrowBook(Book book) {
        if (borrowedBooks.size() < 3 && book.borrowBook()) {
            borrowedBooks.add(book);
            System.out.println("Libro prestado con éxito.");
        } else {
            System.out.println("Límite alcanzado o libro no disponible.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            System.out.println("Libro devuelto.");
        }
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
}