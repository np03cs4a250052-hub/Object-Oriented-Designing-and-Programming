package workshop4;

public class Task3 {
	public static void main(String[] args) {
		//checked exception
		try {
			java.io.FileReader file = new java.io.FileReader("text.txt");
		}
		catch(java.io.IOException e) {
			System.out.println("IOException");
		}
		//Unchecked exception
		try {
			int result = 10/0;
			System.out.println(result);
		}
		catch(ArithmeticException e){
			System.out.println("Unchecked exception, Arithmetic exception");
		}
		//error
		try {
			show();
		}
		catch(StackOverflowError e) {
			System.out.println("Error, Stack overflow error");
		}
	}
	static void show() {
		show();
	}
}
