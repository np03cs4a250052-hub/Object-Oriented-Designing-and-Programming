package Tutorial4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task3 {
	public static void main(String[] args) {
		try {
			File f = new File("text.txt");
			Scanner sc = new Scanner(f);
			System.out.println("File opend");
			sc.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("File not found");
		}
	}

}
