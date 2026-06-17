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
import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private List<Loan> currentLoans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.currentLoans = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Loan> getCurrentLoans() { return currentLoans; }

    public void addLoan(Loan loan) { this.currentLoans.add(loan); }
    public void removeLoan(Loan loan) { this.currentLoans.remove(loan); }

    @Override
    public String toString() {
        return String.format("Member [ID: %s, Name: %s, Active Loans: %d]", 
                memberId, name, currentLoans.size());
    }
}
public class Loan {
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;

    public Loan(Member member, Book book, String borrowDate, String dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return String.format("Loan [Member: %s, Book: '%s', Due: %s]", 
                member.getName(), book.getTitle(), dueDate);
    }
}
