package workshop1;

import java.util.Scanner;

public class task9 {
	public static void main(String[] args) {
		double r;
		Scanner sc = new Scanner (System.in);
		 System.out.println("enter the radius of the circle: ");
		 r = sc.nextDouble();
		 
		double A= Math.PI * r * r;
		System.out.println("The area of the circle is " + A);
		 sc.close();
	}
}
