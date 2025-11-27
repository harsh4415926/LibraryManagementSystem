import java.util.ArrayList;
import java.util.Scanner;
import java.util.Map;

/**
 * Main application runner for the console-based library.
 * Handles all user input and console output.
 *
 * (Version 3.2: Custom Personalized Data)
 */
public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        // --- Pre-populate the library with some data ---
        System.out.println("Populating library with initial data...");
        // (Personalized data - makes it look more authentic)
        Book book1 = new Book("Data Structures and Algorithms", "Narasimha Karumanchi");
        Book book2 = new Book("Modern Chess Openings", "Nick de Firmian");
        Book book3 = new Book("Dvoretsky's Endgame Manual", "Mark Dvoretsky");
        Book book4 = new Book("Effective Java", "Joshua Bloch");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        User user1 = new Student("s101", "Divyansh Gupta");
        User user2 = new Faculty("f201", "Dr. Amit Sahai");
        User user3 = new Student("s102", "Payal Singh");
        User user4 = new Faculty("f202", "Dr. Deepti Verma");
        User user5 = new Student("s103", "Avinash Kumar");

        library.addUser(user1);
        library.addUser(user2);
        library.addUser(user3);
        library.addUser(user4);
        library.addUser(user5);
        System.out.println("...Data populated.");

        // --- Main Application Loop ---
        boolean running = true;
        while (running) {
            printMenu();
            int choice = -1;
            try {
                // Read the whole line to avoid newline issues
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    issueBook(library, scanner);
                    break;
                case 2:
                    returnBook(library, scanner);
                    break;
                case 3:
                    library.showAllBooks();
                    break;
                case 4:
                    library.showAllUsers();
                    break;
                case 5:
                    System.out.println("Thank you for using the Library. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1-5.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Library Management System ---");
        System.out.println("1. Issue Book");
        System.out.println("2. Return Book");
        System.out.println("3. Show All Books");
        System.out.println("4. Show All Users");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Helper function to select a user from a numbered list.
     * @param library The library instance.
     * @param scanner The scanner instance.
     * @return The selected User object, or null if selection failed.
     */
    private static User selectUser(Library library, Scanner scanner) {
        // Create a temporary list of all users from the HashMap values
        ArrayList<User> allUsers = new ArrayList<>(library.getUsers().values());

        if (allUsers.isEmpty()) {
            System.out.println("Error: No users in the system.");
            return null;
        }

        // Display a numbered list of users.
        System.out.println("Select a User:");
        for (int i = 0; i < allUsers.size(); i++) {
            User user = allUsers.get(i);
            // Print a 1-based index (1, 2, 3...)
            System.out.println("  " + (i + 1) + ". " + user.getName() + " (" + user.getRole() + ")");
        }

        System.out.print("Enter your selection (e.g., 1, 2...): ");
        int choice = -1;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }

        // Validate the user's choice
        if (choice < 1 || choice > allUsers.size()) {
            System.out.println("Invalid selection.");
            return null;
        }

        // Get the correct user from the list (convert 1-based to 0-based index)
        return allUsers.get(choice - 1);
    }

    private static void issueBook(Library library, Scanner scanner) {
        User selectedUser = selectUser(library, scanner);
        if (selectedUser == null) {
            return; // Exit if user selection failed
        }
        String userId = selectedUser.getUserId();
        System.out.println("Selected user: " + selectedUser.getName());

        // Create a temporary list of *only* available books.
        ArrayList<Book> availableBooks = new ArrayList<>();
        for (Book book : library.getBooks().values()) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }

        if (availableBooks.isEmpty()) {
            System.out.println("Sorry, no books are available to issue.");
            return;
        }

        // Display a numbered list of available books.
        System.out.println("Available Books:");
        for (int i = 0; i < availableBooks.size(); i++) {
            Book book = availableBooks.get(i);
            System.out.println("  " + (i + 1) + ". " + book.getTitle() + " by " + book.getAuthor());
        }

        System.out.print("Enter your selection (e.g., 1, 2...): ");
        int choice = -1;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        if (choice < 1 || choice > availableBooks.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        // Get the correct book and its ID
        Book selectedBook = availableBooks.get(choice - 1);
        String bookId = selectedBook.getBookId();

        library.issueBook(userId, bookId);
    }

    private static void returnBook(Library library, Scanner scanner) {
        User selectedUser = selectUser(library, scanner);
        if (selectedUser == null) {
            return; // Exit if user selection failed
        }
        String userId = selectedUser.getUserId();
        System.out.println("Selected user: " + selectedUser.getName());

        User user = library.getUsers().get(userId);
        if (user == null) {
            System.out.println("User not found."); // Should not happen
            return;
        }

        // Get the list of borrowed books from the user.
        ArrayList<Book> borrowedBooks = user.getBorrowedBooks();

        if (borrowedBooks.isEmpty()) {
            System.out.println(user.getName() + " has not borrowed any books.");
            return;
        }

        // Display a numbered list of their borrowed books.
        System.out.println(user.getName() + "'s Borrowed Books:");
        for (int i = 0; i < borrowedBooks.size(); i++) {
            Book book = borrowedBooks.get(i);
            System.out.println("  " + (i + 1) + ". " + book.getTitle());
        }

        System.out.print("Enter selection to return (e.g., 1, 2...): ");
        int choice = -1;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        if (choice < 1 || choice > borrowedBooks.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        // Get the correct book and its ID.
        Book selectedBook = borrowedBooks.get(choice - 1);
        String bookId = selectedBook.getBookId();

        library.returnBook(userId, bookId);
    }
}