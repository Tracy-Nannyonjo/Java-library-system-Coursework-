public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Overloaded Constructor 1
    public Book(String isbn, String title) {
        this(isbn, title, "Unknown Author");
    }

    // Overloaded Constructor 2
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true; // Initially available
    }

    // Getters and Mutators
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("Book [ISBN: %s, Title: %s, Author: %s, Status: %s]", 
                isbn, title, author, available ? "Available" : "On Loan");
    }
}
