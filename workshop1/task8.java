package workshop1;

import java.util.Scanner;

public class task8 {
	public static void main(String[] args) {
		int a, b, c, d, e;
		double f;
		System.out.println("Enter the value of a and b :");
		Scanner sc = new Scanner(System.in);
		
		a = sc.nextInt();
		b = sc.nextInt();
		c=a+b;
		d=a-b;
		e=a*b;
		f=a/b;
		System.out.println("The sum is " + c);
		System.out.println("The difference is " + d);
		System.out.println("The product is " + e);
		System.out.println("The division is " + f);
		sc.close();
	}

}
