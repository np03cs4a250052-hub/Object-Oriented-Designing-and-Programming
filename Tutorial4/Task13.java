
package Tutorial4;

import java.util.Scanner;

class InvalidNameException extends Exception {

    public InvalidNameException(String message) {
        super(message);
    }

}

public class Task13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                throw new InvalidNameException("Name cannot be empty!");
            }

            if (!name.matches("[a-zA-Z ]+")) {
                throw new InvalidNameException("Name must contain only letters!");
            }

            System.out.println("Your name is: " + name);

        }

        catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
