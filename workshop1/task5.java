package workshop1;

import java.util.Scanner;

public class task5 {
	public static void main(String[] args) {
		double l;
		Scanner sc = new Scanner (System.in);
		 System.out.println("enter the lenght of the side of a square: ");
		 l = sc.nextDouble();
		 
		double A= l*l;
		System.out.println("The area of the square is " + A);
		 sc.close();
	}

}
