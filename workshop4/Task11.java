package workshop4;

import java.io.IOException;

public class Task11 {
	static void method1() throws IOException{
		throw new IOException("Something went wrong");
	}
	 static void method2() throws IOException {
	        method1();
	    }
	 public static void main(String[] args) {

	        try {
	            method2();
	        }
	        catch (IOException e) {
	            System.out.println("Exception handled: " + e.getMessage());
	        }

	    }
}
