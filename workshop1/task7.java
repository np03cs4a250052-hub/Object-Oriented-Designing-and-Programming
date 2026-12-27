package workshop1;

import java.util.Scanner;

public class task7 {
	public static void main(String[] args) {
		int P, R, T;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Principal amount: ");
		P = sc.nextInt();
		
		System.out.println("Enter the Rate of Interest: ");
		R = sc.nextInt();
		
		System.out.println("Enter the Time period: ");
		T = sc.nextInt();
		
		int SI = (P*T*R)/100 ;
		System.out.println("The simple interest is " + SI);
		sc.close();
	}

}
