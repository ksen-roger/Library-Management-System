// Main.java
import java.util.Scanner;

public class Main {
    private static Library library;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        library = new Library("City Central Library");

        // Add some sample data
        initializeSampleData();

        // Main menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    addUser();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    library.displayAllBooks();
                    break;
                case 6:
                    library.displayAvailableBooks();
                    break;
                case 7:
                    library.displayAllUsers();
                    break;
                case 8:
                    searchBooks();
                    break;
                case 9:
                    viewBookDetails();
                    break;
                case 10:
                    viewUserDetails();
                    break;
                case 11:
                    library.displayStatistics();
                    break;
                case 0:
                    System.out.println("\nThank you for using the Library Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1.  Add Book");
        System.out.println("2.  Register User");
        System.out.println("3.  Issue Book");
        System.out.println("4.  Return Book");
        System.out.println("5.  Display All Books");
        System.out.println("6.  Display Available Books");
        System.out.println("7.  Display All Users");
        System.out.println("8.  Search Books");
        System.out.println("9.  View Book Details");
        System.out.println("10. View User Details");
        System.out.println("11. Library Statistics");
        System.out.println("0.  Exit");
        System.out.println("=".repeat(50));
    }

    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();

        if (bookId.isEmpty() || title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            System.out.println("✗ All fields are required!");
            return;
        }

        Book book = new Book(bookId, title, author, isbn);
        library.addBook(book);
    }

    private static void addUser() {
        System.out.println("\n--- Register New User ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();

        if (userId.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            System.out.println("✗ All fields are required!");
            return;
        }

        User user = new User(userId, name, email, phone);
        library.addUser(user);
    }

    private static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();

        library.issueBook(bookId, userId);
    }

    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();

        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();

        library.returnBook(bookId, userId);
    }

    private static void searchBooks() {
        System.out.println("\n--- Search Books ---");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.print("Enter choice: ");
        int choice = getIntInput("");

        switch (choice) {
            case 1:
                System.out.print("Enter title to search: ");
                String title = scanner.nextLine().trim();
                library.searchBooksByTitle(title);
                break;
            case 2:
                System.out.print("Enter author to search: ");
                String author = scanner.nextLine().trim();
                library.searchBooksByAuthor(author);
                break;
            default:
                System.out.println("✗ Invalid choice!");
        }
    }

    private static void viewBookDetails() {
        System.out.print("\nEnter Book ID: ");
        String bookId = scanner.nextLine().trim();

        Book book = library.findBookById(bookId);
        if (book != null) {
            book.displayInfo();
        } else {
            System.out.println("✗ Book not found!");
        }
    }

    private static void viewUserDetails() {
        System.out.print("\nEnter User ID: ");
        String userId = scanner.nextLine().trim();

        User user = library.findUserById(userId);
        if (user != null) {
            user.displayInfo();
        } else {
            System.out.println("✗ User not found!");
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }

    private static void initializeSampleData() {
        // Add sample books
        library.addBook(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565"));
        library.addBook(new Book("B002", "To Kill a Mockingbird", "Harper Lee", "978-0061120084"));
        library.addBook(new Book("B003", "1984", "George Orwell", "978-0451524935"));
        library.addBook(new Book("B004", "Pride and Prejudice", "Jane Austen", "978-0141439518"));
        library.addBook(new Book("B005", "The Catcher in the Rye", "J.D. Salinger", "978-0316769174"));

        // Add sample users
        library.addUser(new User("U001", "John Doe", "john@email.com", "1234567890"));
        library.addUser(new User("U002", "Jane Smith", "jane@email.com", "9876543210"));
        library.addUser(new User("U003", "Bob Johnson", "bob@email.com", "5555555555"));

        System.out.println("\n✓ Sample data initialized successfully!");
    }
}