package workshop1;

import java.util.Scanner;

public class task4 {
	public static  void main(String[] args) {
		int a, b, c;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the lenght of one of the side of the triangle: ");
		a = sc.nextInt();
		
		System.out.println("Enter the lenght of second side of the triangle: ");
		b = sc.nextInt();
		
		System.out.println("Enter the lenght of third side of the triangle: ");
		c = sc.nextInt();
		
		double s = (a+b+c)/2.0;
		double A = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		System.out.println("The area of the rectangle is " + A);
		sc.close();
	}

}
