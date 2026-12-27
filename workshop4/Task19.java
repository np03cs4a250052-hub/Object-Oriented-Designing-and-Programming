package workshop4;
import java.util.Scanner;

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
public class Task19 {
    static void checkDetails(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }
        System.out.println("Details are valid");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        try {
            checkDetails(age, marks);
        }
        catch (InvalidAgeException e) {
            System.out.println("Invalid Age: " + e.getMessage());
        }
        catch (InvalidMarksException e) {
            System.out.println("Invalid Marks: " + e.getMessage());
        }

        sc.close();
    }
}
