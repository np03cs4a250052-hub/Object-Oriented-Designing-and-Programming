package Tutorial4;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class Task7 {
    public static void main(String[] args) {
        try {
            File file = new File("data.txt");
            FileReader reader = new FileReader(file);
            System.out.println("File opened successfully!");
            try {
                int num1 = 10;
                int num2 = 0;
                int result = num1 / num2;
                System.out.println("Result: " + result);
            }
            catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero!");
            }
            reader.close();
        }
        catch (IOException e) {
            System.out.println("File error! File not found or cannot be read.");
        }
    }
}
