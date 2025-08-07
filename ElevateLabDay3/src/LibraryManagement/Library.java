package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public void registerUser(User user) {
        users.add(user);
        System.out.println("User registered: " + user.getName());
    }

    public void issueBook(String title, String userName) {
        Book bookToIssue = findBookByTitle(title);
        User user = findUserByName(userName);

        if (bookToIssue == null) {
            System.out.println("Book not found.");
        } else if (user == null) {
            System.out.println("User not registered.");
        } else if (bookToIssue.isIssued()) {
            System.out.println("Book is already issued.");
        } else {
            bookToIssue.issue();
            user.borrowBook(bookToIssue);
            System.out.println("Book issued to " + user.getName() + ": " + bookToIssue.getTitle());
        }
    }

    public void returnBook(String title, String userName) {
        User user = findUserByName(userName);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        Book bookToReturn = null;
        for (Book b : user.getBorrowedBooks()) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                bookToReturn = b;
                break;
            }
        }

        if (bookToReturn == null) {
            System.out.println("This user hasn't borrowed the book.");
        } else {
            bookToReturn.returnBook();
            user.returnBook(bookToReturn);
            System.out.println("Book returned: " + bookToReturn.getTitle());
        }
    }

    public void showAvailableBooks() {
        System.out.println("Available Books:");
        for (Book b : books) {
            if (!b.isIssued()) {
                System.out.println(b);
            }
        }
    }

    public void showUserBorrowedBooks(String userName) {
        User user = findUserByName(userName);
        if (user != null) {
            System.out.println(user.getName() + " has borrowed:");
            for (Book b : user.getBorrowedBooks()) {
                System.out.println(b);
            }
        } else {
            System.out.println("User not found.");
        }
    }

    private Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    private User findUserByName(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }
}
