package Tutorial4;
import java.io.FileWriter;
import java.io.IOException;

public class Task15 {

    public static void main(String[] args) {

        try (FileWriter writer = new FileWriter("data.txt")) {

            writer.write("Hello! Welcome to Java Programming.");

            System.out.println("Data written successfully!");

        }

        catch (IOException e) {

            System.out.println("An error occurred: " + e.getMessage());

        }

    }
}
