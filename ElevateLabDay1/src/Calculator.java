import java.util.Scanner;

public class Calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    private static void printMenu() {
        System.out.println("\n=== Basic Calculator ===");
        System.out.println("Choose operation:");
        System.out.println("1) Add (+)");
        System.out.println("2) Subtract (-)");
        System.out.println("3) Multiply (*)");
        System.out.println("4) Divide (/)");
        System.out.println("5) Exit");
        System.out.print("Enter choice (1-5): ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1", "+" -> performOperation(scanner, "add");
                case "2", "-" -> performOperation(scanner, "subtract");
                case "3", "*" -> performOperation(scanner, "multiply");
                case "4", "/" -> performOperation(scanner, "divide");
                case "5" -> {
                    System.out.println("Exiting calculator. Goodbye!");
                    keepRunning = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-5.");
            }
        }

        scanner.close();
    }

    private static void performOperation(Scanner scanner, String op) {
        try {
            System.out.print("Enter first number: ");
            double num1 = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter second number: ");
            double num2 = Double.parseDouble(scanner.nextLine().trim());

            double result;
            switch (op) {
                case "add" -> result = add(num1, num2);
                case "subtract" -> result = subtract(num1, num2);
                case "multiply" -> result = multiply(num1, num2);
                case "divide" -> result = divide(num1, num2);
                default -> throw new IllegalStateException("Unknown operation: " + op);
            }

            System.out.printf("Result: %.6f%n", result);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input. Please enter valid numeric values.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
