package Tutorial4;
public class Task11 {
    public static void main(String[] args) {
        try {
            method1();
        }
        catch (Exception e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }
    public static void method1() throws Exception {
        System.out.println("Inside method1");
        method2();
    }
    public static void method2() throws Exception {
        System.out.println("Inside method2");
        method3();
    }
    public static void method3() throws Exception {

        System.out.println("Inside method3");

        throw new Exception("Something went wrong!");

    }
}
