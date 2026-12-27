package workshop1;

import java.util.Scanner;

public class task6 {
	public static void main(String[] args) {
		double Celsius;
		double fahrenheit;
		 System.out.println("Enter the temperature in Celsius: ");
		 
		 Scanner sc = new Scanner (System.in);
		 Celsius = sc.nextDouble();
		 
		 fahrenheit = (Celsius * (9.0/5.0)) + 32;
		 System.out.println("The temperature in Fahrenheit is " + fahrenheit);
		 sc.close();
	}

}
