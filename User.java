// User.java
import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private List<String> borrowedBooks;
    private static final int MAX_BOOKS = 3;

    public User(String userId, String name, String email, String phoneNumber) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public List<String> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }

    public int getBorrowedBooksCount() {
        return borrowedBooks.size();
    }

    public boolean canBorrowMore() {
        return borrowedBooks.size() < MAX_BOOKS;
    }

    public boolean addBorrowedBook(String bookId) {
        if (canBorrowMore()) {
            borrowedBooks.add(bookId);
            return true;
        }
        return false;
    }

    public boolean removeBorrowedBook(String bookId) {
        return borrowedBooks.remove(bookId);
    }

    public boolean hasBorrowed(String bookId) {
        return borrowedBooks.contains(bookId);
    }

    public void displayInfo() {
        System.out.println("\n--- User Details ---");
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Books Borrowed: " + borrowedBooks.size() + "/" + MAX_BOOKS);
        if (!borrowedBooks.isEmpty()) {
            System.out.println("Book IDs: " + borrowedBooks);
        }
    }

    @Override
    public String toString() {
        return String.format("%-10s %-20s %-25s %-15s %d/%d books",
                userId, name, email, phoneNumber, borrowedBooks.size(), MAX_BOOKS);
    }
}
