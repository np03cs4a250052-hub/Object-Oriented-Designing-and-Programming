package workshop4;

public class Task8 {

    static int show() {

        try {
            System.out.println("Inside try block");
            return 10;
        }
        catch (Exception e) {
            System.out.println("Inside catch block");
            return 20;
        }
        finally {
            System.out.println("Finally block executed");
        }
    }

    public static void main(String[] args) {

        int result = show();
        System.out.println("Returned value: " + result);

    }
}
