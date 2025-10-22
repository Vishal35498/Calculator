// UserInterface.java
// This class handles user interactions and calls Calculator methods.

import java.util.Scanner;  // Import Scanner for user input

public class UserInterface {
    private Scanner scanner;  // Scanner object for input
    private Calculator calculator;  // Reference to Calculator class

    // Constructor to initialize objects
    public UserInterface() {
        scanner = new Scanner(System.in);
        calculator = new Calculator();
    }

    // Main menu method
    public void mainMenu() {
        boolean exit = false;  // Flag to control loop
        while (!exit) {
            System.out.println("Welcome to the Calculator Application!");
            System.out.println("1. Add Numbers");
            System.out.println("2. Subtract Numbers");
            System.out.println("3. Multiply Numbers");
            System.out.println("4. Divide Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = getIntInput();  // Get validated integer input

            switch (choice) {
                case 1:
                    performAddition();
                    break;
                case 2:
                    performSubtraction();
                    break;
                case 3:
                    performMultiplication();
                    break;
                case 4:
                    performDivision();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting the application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();  // Close scanner when done
    }

    // Method for addition
    public void performAddition() {
        System.out.print("How many numbers to add? (2 or 3): ");
        int count = getIntInput();

        if (count == 2) {
            System.out.print("Enter first number: ");
            double a = getDoubleInput();  // Allow double for flexibility
            System.out.print("Enter second number: ");
            double b = getDoubleInput();
            double result = calculator.add(a, b);
            System.out.println("Result: " + result);
        } else if (count == 3) {
            System.out.print("Enter first number: ");
            int a = getIntInput();
            System.out.print("Enter second number: ");
            int b = getIntInput();
            System.out.print("Enter third number: ");
            int c = getIntInput();
            int result = calculator.add(a, b, c);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Invalid number of inputs. Only 2 or 3 allowed.");
        }
    }

    // Method for subtraction
    public void performSubtraction() {
        System.out.print("Enter first number: ");
        int a = getIntInput();
        System.out.print("Enter second number: ");
        int b = getIntInput();
        int result = calculator.subtract(a, b);
        System.out.println("Result: " + result);
    }

    // Method for multiplication
    public void performMultiplication() {
        System.out.print("Enter first number: ");
        double a = getDoubleInput();
        System.out.print("Enter second number: ");
        double b = getDoubleInput();
        double result = calculator.multiply(a, b);
        System.out.println("Result: " + result);
    }

    // Method for division with exception handling
    public void performDivision() {
        System.out.print("Enter first number: ");
        int a = getIntInput();
        System.out.print("Enter second number: ");
        int b = getIntInput();
        try {
            double result = calculator.divide(a, b);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Helper method to get integer input with validation
    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter an integer: ");
            }
        }
    }

    // Helper method to get double input with validation
    private double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    // Main method to start the app
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.mainMenu();
    }
}
