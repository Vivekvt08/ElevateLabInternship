import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the name of the notes file (e.g., myNotes.txt): ");
        String fileName = scanner.nextLine();

        NotesManager manager = new NotesManager(fileName);
        int choice;

        do {
            System.out.println("\n==== Notes App ====");
            System.out.println("1. Write a new note (overwrite)");
            System.out.println("2. Append a note");
            System.out.println("3. View all notes");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String noteOverwrite = scanner.nextLine();
                    manager.writeNote(noteOverwrite, false);
                    break;
                case 2:
                    System.out.print("Enter your note: ");
                    String noteAppend = scanner.nextLine();
                    manager.writeNote(noteAppend, true);
                    break;
                case 3:
                    manager.readNotes();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
