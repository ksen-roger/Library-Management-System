// Book.java
public class Book {
    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;
    private String issuedTo;

    public Book(String bookId, String title, String author, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
        this.issuedTo = null;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setIssuedTo(String userId) {
        this.issuedTo = userId;
    }

    public void displayInfo() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Status: " + (isAvailable ? "Available" : "Issued to " + issuedTo));
    }

    @Override
    public String toString() {
        return String.format("%-10s %-30s %-20s %-15s %-10s",
                bookId, title, author, isbn, (isAvailable ? "Available" : "Issued"));
    }
}