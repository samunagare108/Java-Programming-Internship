
import java.util.ArrayList;

public class Library extends LibraryOperations  {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void borrowBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    public void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }
}
