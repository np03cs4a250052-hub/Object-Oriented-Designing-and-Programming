package Tutorial4;

import java.util.ArrayList;

public class Task1 {
	public static void main(String[] args) {
		//try {
			//int output = 10/0;
			//System.out.println("The output: " + output);
		//}
		//catch(ArithmeticException e){
			//System.out.println("Arithmetic exception, canot divide by zero");
		//
		//}
		try {
			int arr[] = new int[3];
			System.out.println("Acess Element 3" + arr[3]);
			}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(" Index 3 out of bounds for length 3");
			}
		
	}

}
