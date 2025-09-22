import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private String status;
    private LocalDate dueDate;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.status = "available";
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getStatus() { return status; }
    public LocalDate getDueDate() { return dueDate; }

    public void setStatus(String status) {
        if (status.equals("available") || status.equals("borrowed") || status.equals("reserved")) {
            this.status = status;
        } else {
            System.out.println("Estado inválido.");
        }
    }

    public boolean borrowBook() {
        if (status.equals("available")) {
            status = "borrowed";
            dueDate = LocalDate.now().plusDays(7);
            return true;
        }
        System.out.println("Libro no disponible.");
        return false;
    }

    public void returnBook() {
        status = "available";
        dueDate = null;
    }
}