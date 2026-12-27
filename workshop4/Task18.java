package workshop4;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
public class Task18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter filename: ");
		String filename= sc.nextLine();
		try {
			BufferedReader br = new BufferedReader(new FileReader(filename));
			String line;
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
			br.close();
		}
		catch(FileNotFoundException e){
			System.out.println("Error: file not found");
		}
		catch(IOException e) {
			System.out.println("Error reading file");
		}
		sc.close();
	}

}
