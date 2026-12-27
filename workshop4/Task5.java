package workshop4;

import java.util.Scanner;

public class Task5 {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter your age: ");
		int age = sc.nextInt();
		
		try {
			if (age < 0) {
				throw new IllegalArgumentException ("Age cannot be negative");
			}
			System.out.println("Your age : " + age);
		}
		catch(IllegalArgumentException e){
			System.out.println("invalid input: " + e.getMessage());
		}
		sc.close();
	}
}
