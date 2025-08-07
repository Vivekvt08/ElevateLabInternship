package LibraryManagement;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Adding some default books
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Data Structures", "Robert Lafore"));
        library.addBook(new Book("OOP in Java", "Bjarne Stroustrup"));

        System.out.print("Enter your name to register: ");
        String userName = sc.nextLine();
        User user = new User(userName);
        library.registerUser(user);

        int choice;
        do {
            System.out.println("\n----- LIBRARY MENU -----");
            System.out.println("1. View Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View My Borrowed Books");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    library.showAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter book title to issue: ");
                    String bookToIssue = sc.nextLine();
                    library.issueBook(bookToIssue, userName);
                    break;
                case 3:
                    System.out.print("Enter book title to return: ");
                    String bookToReturn = sc.nextLine();
                    library.returnBook(bookToReturn, userName);
                    break;
                case 4:
                    library.showUserBorrowedBooks(userName);
                    break;
                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}

