
package Tutorial4;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Task6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int result = 100 / num;

            System.out.println("Result: " + result);

        }

        catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");
        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }

        sc.close();
    }
}
