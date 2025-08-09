import java.io.*;

public class NotesManager {
    private String fileName;

    public NotesManager(String fileName) {
        this.fileName = fileName;
    }

    public void writeNote(String note, boolean append) {
        try (FileWriter fw = new FileWriter(fileName, append)) {
            fw.write(note + System.lineSeparator());
            System.out.println("Note saved successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void readNotes() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("\n--- All Notes in " + fileName + " ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("----------------------------------");
        } catch (FileNotFoundException e) {
            System.out.println("No notes found in " + fileName + ". Please add some first.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
