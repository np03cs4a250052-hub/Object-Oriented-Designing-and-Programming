package workshop4;
// Custom checked exception
class InvalidNumberException extends Exception {
    InvalidNumberException(String message) {
        super(message);
    }
}
public class Task13 {
    static void checkNumber(int number) throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException("Number cannot be negative");
        }

        System.out.println("Valid number: " + number);
    }
    public static void main(String[] args) {
        // Checked exception
        try {
            checkNumber(-5);
        }
        catch (InvalidNumberException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }

        // Unchecked exception
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero");
        }
    }
}
