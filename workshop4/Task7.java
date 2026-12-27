package workshop4;

public class Task7 {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        finally {
            System.out.println("Finally block is executed");
        }

    }
}