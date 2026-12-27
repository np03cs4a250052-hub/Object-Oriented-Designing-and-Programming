package workshop4;
public class Task12 {

    static void checkNumber() {
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught in checkNumber()");
            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception rethrown and handled in main()");
        }

    }
}
