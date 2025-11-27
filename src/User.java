import java.util.ArrayList;

/**
 * This is an ABSTRACT class representing a User.
 * It demonstrates ABSTRACTION and INHERITANCE.
 * * 1. ABSTRACTION: You cannot create a generic "User". You must create a
 * specific type of user (like a Student or Faculty). It defines the
 * "contract" or "template" for what a user is.
 * * 2. INHERITANCE: Concrete classes like Student and Faculty will 'extend'
 * this class, inheriting its fields and methods.
 * * 3. ENCAPSULATION: User data (name, id, borrowedBooks) is protected.
 */
public abstract class User {
    // 'protected' so subclasses can access them directly if needed,
    // but 'private' with getters is often preferred. We use private.
    private String userId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    /**
     * Constructor for the User abstract class.
     * @param userId The user's ID.
     * @param name The user's name.
     */
    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // --- Abstract Method ---
    /**
     * This is an ABSTRACT method.
     * Subclasses (Student, Faculty) MUST provide their own implementation.
     * This is a key part of ABSTRACTION and POLYMORPHISM.
     * @return The specific role of the user.
     */
    public abstract String getRole();

    /**
     * This is another abstract method demonstrating POLYMORPHISM.
     * Each user type can have a different loan period.
     * @return The maximum number of days this user can borrow a book.
     */
    public abstract int getMaxLoanPeriod();

    // --- Concrete Methods (Inherited by all subclasses) ---

    /**
     * Adds a book to the user's borrowed list.
     * @param book The book to be borrowed.
     */
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    /**
     * Removes a book from the user's borrowed list.
     * @param book The book to be returned.
     */
    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    // --- Getters ---

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    /**
     * Overriding toString() for easy printing.
     * @return A string representation of the User.
     */
    @Override
    public String toString() {
        return "User{" +
                "ID='" + userId + '\'' +
                ", Name='" + name + '\'' +
                ", Role='" + getRole() + '\'' + // Calls the polymorphic method
                ", LoanPeriod=" + getMaxLoanPeriod() + " days" + // Calls polymorphic method
                ", BorrowedBooks=" + borrowedBooks.size() +
                '}';
    }
}