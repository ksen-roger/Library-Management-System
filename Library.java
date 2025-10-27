// Library.java
import java.util.ArrayList;
import java.util.List;

public class Library {
    private String libraryName;
    private List<Book> books;
    private List<User> users;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✓ Book added successfully: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("✓ User registered successfully: " + user.getName());
    }

    public Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                return book;
            }
        }
        return null;
    }

    public User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equalsIgnoreCase(userId)) {
                return user;
            }
        }
        return null;
    }

    public boolean issueBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }

        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println("✗ Book is already issued to another user!");
            return false;
        }

        if (!user.canBorrowMore()) {
            System.out.println("✗ User has reached maximum borrowing limit!");
            return false;
        }

        book.setAvailable(false);
        book.setIssuedTo(userId);
        user.addBorrowedBook(bookId);

        System.out.println("✓ Book issued successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  User: " + user.getName());
        return true;
    }

    public boolean returnBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }

        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }

        if (book.isAvailable()) {
            System.out.println("✗ This book is not currently issued!");
            return false;
        }

        if (!book.getIssuedTo().equals(userId)) {
            System.out.println("✗ This book was not issued to this user!");
            return false;
        }

        book.setAvailable(true);
        book.setIssuedTo(null);
        user.removeBorrowedBook(bookId);

        System.out.println("✓ Book returned successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  User: " + user.getName());
        return true;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\nNo books in the library.");
            return;
        }

        System.out.println("\n=== " + libraryName + " - All Books ===");
        System.out.println(String.format("%-10s %-30s %-20s %-15s %-10s",
                "Book ID", "Title", "Author", "ISBN", "Status"));
        System.out.println("-".repeat(90));
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayAvailableBooks() {
        System.out.println("\n=== Available Books ===");
        System.out.println(String.format("%-10s %-30s %-20s %-15s",
                "Book ID", "Title", "Author", "ISBN"));
        System.out.println("-".repeat(80));

        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(String.format("%-10s %-30s %-20s %-15s",
                        book.getBookId(), book.getTitle(), book.getAuthor(), book.getIsbn()));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }

    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("\nNo users registered.");
            return;
        }

        System.out.println("\n=== All Registered Users ===");
        System.out.println(String.format("%-10s %-20s %-25s %-15s %-10s",
                "User ID", "Name", "Email", "Phone", "Borrowed"));
        System.out.println("-".repeat(85));
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void searchBooksByTitle(String title) {
        System.out.println("\n=== Search Results for: " + title + " ===");
        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found with that title.");
        }
    }

    public void searchBooksByAuthor(String author) {
        System.out.println("\n=== Books by: " + author + " ===");
        boolean found = false;

        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by that author.");
        }
    }

    public void displayStatistics() {
        int totalBooks = books.size();
        int availableBooks = 0;
        int issuedBooks = 0;

        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                issuedBooks++;
            }
        }

        System.out.println("\n=== " + libraryName + " - Statistics ===");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Issued Books: " + issuedBooks);
        System.out.println("Registered Users: " + users.size());
    }
}
