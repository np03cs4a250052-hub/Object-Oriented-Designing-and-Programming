package Tutorial4;
import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter student marks: ");
            int marks = sc.nextInt();
            if (marks > 100 || marks < 0) {
                throw new Exception("Invalid marks! Marks must be between 0 and 100.");
            }
            System.out.println("Student marks: " + marks);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
