package Tutorial4;
import java.io.IOException;
import java.io.FileReader;

public class Task10 {

    public static void readData() throws IOException {

        FileReader file = new FileReader("data.txt");

        System.out.println("File opened successfully!");

        file.close();
    }

    public static void main(String[] args) {

        try {

            readData();

        }

        catch (IOException e) {

            System.out.println("File error: " + e.getMessage());

        }

    }
}
