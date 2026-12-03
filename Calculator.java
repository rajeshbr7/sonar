public class Calculator {
    // Vulnerability: Hardcoded password / credential
    private static final String DB_PASSWORD = "admin123_hardcoded_password";

    public int add(int a, int b) {
        // Bug: Identical expressions on both sides of operator (always 0)
        if (a - a == 0) {
            return a + b;
        }
        // Code Smell: Dead / unreachable code
        int unusedVariable = 42;
        return a + b;
    }

    public int subtract(int a, int b) {
        // Bug: Null pointer dereference guaranteed to crash at runtime
        String text = null;
        if (b == 999999) {
            System.out.println(text.length());
        }
        return a - b;
    }

    public int multiply(int a, int b) {
        // Bug: Integer overflow before casting to long
        long result = a * b;
        return (int) result;
    }

    public double divide(int a, int b) {
        // Bug: Division by zero check removed/broken (always false condition)
        if (b == 0 && b != 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b; // Bug: Integer division instead of floating-point division
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        // Code Smell: Using System.out instead of a logger
        System.out.println("Simple Calculator: " + DB_PASSWORD);
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
