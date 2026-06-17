import java.util.ArrayList;
import java.util.List;

// ==========================================
// 1. BOOK CLASS
// ==========================================
class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    public Book(String isbn, String title) {
        this(isbn, title, "Unknown Author");
    }

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true; 
    }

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

// ==========================================
// 2. LOAN CLASS
// ==========================================
class Loan {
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

// ==========================================
// 3. MEMBER CLASS
// ==========================================
class Member {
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

// ==========================================
// 4. LIBRARY CLASS
// ==========================================
class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean lendBook(String memberId, String isbn, String borrowDate, String dueDate) {
        Book targetBook = null;
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                targetBook = b;
                break;
            }
        }

        Member targetMember = null;
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                targetMember = m;
                break;
            }
        }

        if (targetBook == null || targetMember == null) {
            System.out.println("Error: Registration target details not found.");
            return false;
        }

        if (!targetBook.isAvailable()) {
            System.out.printf(" Transaction Rejected: '%s' is already out on loan!%n", targetBook.getTitle());
            return false;
        }

        targetBook.setAvailable(false);
        Loan newLoan = new Loan(targetMember, targetBook, borrowDate, dueDate);
        targetMember.addLoan(newLoan);
        System.out.printf(" Success: '%s' successfully checked out to %s.%n", targetBook.getTitle(), targetMember.getName());
        return true;
    }

    public boolean returnBook(String isbn) {
        for (Member m : members) {
            for (Loan l : m.getCurrentLoans()) {
                if (l.getBook().getIsbn().equals(isbn)) {
                    l.getBook().setAvailable(true);
                    m.removeLoan(l);
                    System.out.printf(" Success: '%s' returned to inventory.%n", l.getBook().getTitle());
                    return true;
                }
            }
        }
        System.out.println("Error: Return processing failed.");
        return false;
    }

    public void printLibraryState() {
        System.out.println("\n--- CURRENT LIBRARY REGISTER INVENTORY STATE ---");
        System.out.println("Books System Registry:");
        for (Book b : books) System.out.println("  " + b);
        System.out.println("Members Registry:");
        for (Member m : members) System.out.println("  " + m);
        System.out.println("------------------------------------------------\n");
    }
}

// ==========================================
// 5. MAIN DRIVER RUNNER (Must match your filename)
// ==========================================
public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("978-0132350884", "Clean Code"); 
        Book b3 = new Book("978-0131495050", "Head First Design Patterns", "Kathy Sierra");

        Member m1 = new Member("M001", "Kato Paul");
        Member m2 = new Member("M002", "Nalubega Joan");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("=== INITIAL STARTUP BENCHMARK ===");
        library.printLibraryState();

        System.out.println("=== EXECUTING SYSTEM LOGISTICS ===");
        library.lendBook("M001", "978-0134685991", "2026-06-17", "2026-07-01");
        library.lendBook("M002", "978-0132350884", "2026-06-17", "2026-07-01");

        System.out.println("\n--- TESTING DOUBLE-BOOKING CONFLICT ---");
        library.lendBook("M002", "978-0134685991", "2026-06-18", "2026-07-02");

        System.out.println("\n--- CONCLUDING ACTIVE RETURN TRANSACTION ---");
        library.returnBook("978-0134685991");

        System.out.println("=== FINAL UPDATED STATUS ===");
        library.printLibraryState();
    }
}
