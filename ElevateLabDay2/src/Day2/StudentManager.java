package Day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class StudentManager {
    private List<Student> studentList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 0) {
            System.out.println("Invalid ID");
            return;
        }

        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.println("Duplicate ID");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }

        System.out.print("Enter Marks: ");
        int marks = scanner.nextInt();

        if (marks < 0) {
            System.out.println("Marks cannot be negative");
            return;
        }

        Student student = new Student(id, name, marks);
        studentList.add(student);
        System.out.println("Student added");
    }

    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found");
        } else {
            for (Student s : studentList) {
                System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Marks: " + s.getMarks());
            }
        }
    }

    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.print("Enter New Name: ");
                String name = scanner.nextLine().trim();

                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty");
                    return;
                }

                System.out.print("Enter New Marks: ");
                int marks = scanner.nextInt();

                if (marks < 0) {
                    System.out.println("Marks cannot be negative");
                    return;
                }

                s.setName(name);
                s.setMarks(marks);
                System.out.println("Student updated");
                return;
            }
        }

        System.out.println("Student not found");
    }

    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();

        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                System.out.println("Student deleted");
                return;
            }
        }

        System.out.println("Student not found");
    }
}
