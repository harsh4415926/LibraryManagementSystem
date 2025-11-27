import java.util.HashMap;

/**
 * The main Library class.
 * This class holds all the data (books and users) and manages the
 * core logic of issuing and returning books.
 *
 * This class demonstrates ABSTRACTION. The Main class (the "client")
 * doesn't need to know *how* we store books (in a HashMap). It just
 * calls `library.addBook()`. The internal complexity is hidden.
 */
public class Library {

    // Using HashMaps for efficient lookup by ID (O(1) average time)
    // This is a great "why" detail for an interview.
    private HashMap<String, Book> books;
    private HashMap<String, User> users;

    public Library() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }

    // --- Management Methods ---

    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    // --- Core Logic Methods ---

    /**
     * Issues a book to a user.
     * Contains all the business logic for a valid transaction.
     * @param userId The ID of the user.
     * @param bookId The ID of the book.
     */
    public void issueBook(String userId, String bookId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Error: User not found.");
            return;
        }

        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Error: Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Error: Book is currently not available.");
            return;
        }

        // All checks passed!
        book.setAvailable(false);
        user.borrowBook(book);
        System.out.println("Success: '" + book.getTitle() + "' issued to " + user.getName());

        // This is where we see POLYMORPHISM in action!
        // The Library class doesn't need to know if the user is a Student
        // or Faculty. It just calls the method, and the *correct*
        // loan period is fetched automatically.
        System.out.println("Return in: " + user.getMaxLoanPeriod() + " days.");
    }

    /**
     * Returns a book from a user.
     * @param userId The ID of the user.
     * @param bookId The ID of the book.
     */
    public void returnBook(String userId, String bookId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Error: User not found.");
            return;
        }

        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Error: Book not found.");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("Error: This book was not checked out.");
            return;
        }

        // All checks passed!
        book.setAvailable(true);
        user.returnBook(book); // This logic could be expanded to check if the user actually had it
        System.out.println("Success: '" + book.getTitle() + "' returned by " + user.getName());
    }

    // --- Reporting Methods ---

    public void showAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        // Iterate over the values in the HashMap
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void showAllUsers() {
        System.out.println("\n--- All Library Users ---");
        if (users.isEmpty()) {
            System.out.println("No users in system.");
            return;
        }
        for (User user : users.values()) {
            System.out.println(user);
        }
    }

    // --- Helper Getters (for the Main class) ---

    public HashMap<String, Book> getBooks() {
        return books;
    }

    public HashMap<String, User> getUsers() {
        return users;
    }
}
