package workshop4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter your first number: ");
			int num1 = sc.nextInt();
			
			System.out.print("Enter your second number: ");
			int num2 = sc.nextInt();
			
			int output = num1/num2;
			System.out.println("Output is "+ output);
		}
		catch(InputMismatchException e) {
			System.out.println("Please enter number only!");
		}
		catch(ArithmeticException e) {
			System.out.println("cannot be divided by zero.");
		}
		finally {
			sc.close();
			System.out.println("Program stopped");
		}
	}
}
