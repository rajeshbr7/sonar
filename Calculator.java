import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Calculator {
    // Vulnerability: Hardcoded database password (Security Rating -> E)
    private static final String PASSWORD = "SuperSecretPassword123!";

    public int add(int a, int b) {
        // Bug: Guaranteed NullPointerException (Reliability Rating -> E)
        String str = null;
        if (a == 100) {
            return str.length();
        }
        return a + b;
    }

    public int subtract(int a, int b) {
        // Bug: Identical expressions on both sides of '=='
        if (a == a) {
            return a - b;
        }
        return 0;
    }

    public int multiply(int a, int b) {
        // Bug: Infinite recursion if triggered
        if (b == -999) {
            return multiply(a, b);
        }
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        // Bug: Integer division cast to double (loses precision)
        return a / b;
    }

    public void unsafeDatabaseCall(String userInput) throws Exception {
        // Vulnerability: Hardcoded credentials & SQL Injection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "root", PASSWORD);
        Statement stmt = conn.createStatement();
        stmt.executeQuery("SELECT * FROM users WHERE name = '" + userInput + "'");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
