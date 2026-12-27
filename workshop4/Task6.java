package workshop4;

import java.io.IOException;

public class Task6 {

    static void checkFile() throws IOException {
        throw new IOException("File not found");
    }

    public static void main(String[] args) {

        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

    }
}
