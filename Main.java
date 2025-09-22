public class Main {
    public static void main(String[] args) {
        Book libro = new Book("El Principito", "Antoine de Saint-Exupéry", "12345");
        User usuario = new User("001", "Agustín");

        usuario.borrowBook(libro);
        usuario.returnBook(libro);
    }
}