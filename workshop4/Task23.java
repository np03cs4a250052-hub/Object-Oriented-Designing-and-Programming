package workshop4;
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}
public class Task23 {
    public static void main(String[] args) {
        int age = 15;
        int marks = 120;
        try {
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above.");
            }
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Marks must be between 0 and 100.");
            }
            System.out.println("Valid information.");
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
