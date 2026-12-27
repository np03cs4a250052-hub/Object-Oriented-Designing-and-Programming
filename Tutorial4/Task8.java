package Tutorial4;
public class Task8 {
    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 0;
        try {
            int result = num1 / num2;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }
        finally {
            System.out.println("Operation Completed");
        }
    }
}
