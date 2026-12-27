
package Tutorial4;

import java.util.Scanner;

class InvalidScoreException extends Exception {

    public InvalidScoreException(String message) {
        super(message);
    }

}

public class Task12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter score: ");
            int score = sc.nextInt();

            if (score < 0 || score > 50) {
                throw new InvalidScoreException("Invalid score! Score must be between 0 and 50.");
            }

            System.out.println("Valid score: " + score);

        }

        catch (InvalidScoreException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
