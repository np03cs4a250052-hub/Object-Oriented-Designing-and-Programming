package workshop4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter filename:");
        String filename = input.nextLine();
        try {
            File file = new File(filename);
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
        input.close();
    }
}
