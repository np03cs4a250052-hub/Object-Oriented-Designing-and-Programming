package workshop4;
import java.io.FileReader;
import java.io.IOException;

public class Task21 {

    public static void main(String[] args) {

        FileReader reader = null;

        try {
            reader = new FileReader("sample.txt");
            System.out.println("File opened successfully.");

        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed successfully.");
                }
            }
            catch (IOException e) {
                System.out.println("Error while closing file.");
            }
        }
    }
}
