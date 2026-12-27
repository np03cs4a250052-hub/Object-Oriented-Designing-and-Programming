package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Task17 {
	public static void main(String[] args) {
		FileReader file = null;
		try {
			file = new FileReader("test.txt");
			System.out.println("file opened sucessfully");
			int data;
			while((data = file.read()) !=-1) {
				System.out.println((char) data);
			}
		}
		catch(IOException e) {
			System.out.println("error: " + e.getMessage());
		}
		finally {
			try {
				if(file != null){
					file.close();
					System.out.println("\n file closed sucessfully");
				}
			}
			catch(IOException e) {
				System.out.println("Error closing file");
			}
		}
	}

}
