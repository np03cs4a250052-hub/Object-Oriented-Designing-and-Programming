package workshop1;

import java.util.Scanner;

public class task10 {
	public static void main(String[] args) {
		int quantity;
		double price;
		double totalCost;
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter the quantity of items: ");
		 quantity = sc.nextInt();
		 
		 System.out.println("Enter the price per items: ");
		 price = sc.nextDouble();
		 
		 totalCost= quantity*price;
		 System.out.println("the total cost is " + totalCost);
		 
		 sc.close(); 
	}

}
