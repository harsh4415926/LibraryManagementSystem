import java.util.UUID;

/**
 * Represents a single Book.
 * This class demonstrates ENCAPSULATION.
 * All fields are private and accessed via public getters.
 * The only "setter" is for availability, which controls the state of the book.
 */
public class Book {
    // Private fields to encapsulate the data
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    /**
     * Constructor to create a new Book.
     * @param title The title of the book.
     * @param author The author of the book.
     */
    public Book(String title, String author) {
        this.bookId = UUID.randomUUID().toString(); // Generate a unique ID
        this.title = title;
        this.author = author;
        this.isAvailable = true; // New books are available by default
    }

    // --- Public Getters (provides controlled read-only access) ---

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // --- Public Setter (provides controlled write access) ---

    /**
     * Sets the availability status of the book.
     * This is the only mutable property and is controlled by the Library.
     * @param available The new availability status.
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Overriding the toString() method for easy printing.
     * @return A string representation of the Book.
     */
    @Override
    public String toString() {
        return "Book{" +
                "ID='" + bookId + '\'' +
                ", Title='" + title + '\'' +
                ", Author='" + author + '\'' +
                ", Available=" + isAvailable +
                '}';
    }
}
