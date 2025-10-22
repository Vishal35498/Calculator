// Calculator.java
// This class demonstrates method overloading for basic arithmetic operations.

public class Calculator {

    // Overloaded add method for two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Overloaded add method for two doubles
    public double add(double a, double b) {
        return a + b;
    }

    // Overloaded add method for three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Subtract method for two integers
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiply method for two doubles
    public double multiply(double a, double b) {
        return a * b;
    }

    // Divide method for two integers, with exception handling
    public double divide(int a, int b) {
        if (b == 0) {
            // Handle divide-by-zero by throwing an exception
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return (double) a / b;  // Cast to double for decimal results
    }
}