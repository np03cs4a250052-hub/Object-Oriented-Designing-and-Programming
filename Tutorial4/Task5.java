package Tutorial4;

import java.util.Scanner;

public class Task5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter first number: ");
			int num1 = sc.nextInt();
			
			System.out.println("Enter second number: ");
			int num2 = sc.nextInt();
			int output = num1 / num2;
			  System.out.println("Result: " + output);
			  
		}
		catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");

        }
		catch (Exception e) {

            System.out.println("Invalid input! Please enter numbers only.");
        }
		sc.close();
	}
}
