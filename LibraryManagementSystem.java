
import java.util.Scanner;

// Book Class
class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayBookDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: "
                + (available ? "Available" : "Issued"));
    }
}

// Member Class
class Member {

    private int memberId;
    private String memberName;
    private Book borrowedBook;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.borrowedBook = null;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public Book getBorrowedBook() {
        return borrowedBook;
    }

    boolean borrowBook(Book book) {

        if (book == null) {
            System.out.println("Book not found.");
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return false;
        }

        if (borrowedBook != null) {
            System.out.println("Return your current book first.");
            return false;
        }

        book.setAvailable(false);
        borrowedBook = book;

        System.out.println(memberName + " borrowed "
                + book.getBookName() + " successfully.");

        return true;
    }

    boolean returnBook(Book book) {

        if (borrowedBook == null) {
            System.out.println("You have not borrowed any book.");
            return false;
        }

        if (borrowedBook != book) {
            System.out.println("This book was not borrowed by this member.");
            return false;
        }

        book.setAvailable(true);
        borrowedBook = null;

        System.out.println(memberName + " returned "
                + book.getBookName() + " successfully.");

        return true;
    }

    void displayMemberDetails() {

        System.out.println("\nMember ID: " + memberId);
        System.out.println("Member Name: " + memberName);

        if (borrowedBook != null) {
            System.out.println("Borrowed Book: "
                    + borrowedBook.getBookName());
        } else {
            System.out.println("Borrowed Book: None");
        }
    }
}

// Library Class
class Library {

    private Book[] books;
    private Member[] members;

    Library() {

        books = new Book[3];
        members = new Member[3];

        books[0] = new Book(101, "Java Programming", "James Gosling");
        books[1] = new Book(102, "Python Basics", "Guido van Rossum");
        books[2] = new Book(103, "Data Structures", "Mark Allen");

        members[0] = new Member(1, "Hari");
        members[1] = new Member(2, "Ravi");
        members[2] = new Member(3, "Kiran");
    }

    Book findBook(int bookId) {

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    Member findMember(int memberId) {

        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }

    void displayBooks() {

        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            System.out.println();
            book.displayBookDetails();
        }
    }

    void displayMembers() {

        System.out.println("\n===== MEMBER LIST =====");

        for (Member member : members) {
            member.displayMemberDetails();
        }
    }

    void issueBook(int memberId, int bookId) {

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        member.borrowBook(book);
    }

    void returnBook(int memberId, int bookId) {

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        member.returnBook(book);
    }
}

// Main Class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Books");
            System.out.println("2. Display Members");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.displayBooks();
                    break;

                case 2:
                    library.displayMembers();
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int borrowMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int borrowBookId = sc.nextInt();

                    library.issueBook(borrowMemberId, borrowBookId);
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int returnMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int returnBookId = sc.nextInt();

                    library.returnBook(returnMemberId, returnBookId);
                    break;

                case 5:
                    System.out.println("Thank You for Using Library System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
