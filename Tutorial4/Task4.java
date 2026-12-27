package Tutorial4;

public class Task4 {
	public static void main(String[] args) {
		String[] name = {"Kriti", "Munu", "Rash", "Anup", "kri"};
		try {
			System.out.println("Name: " + name[2]);
		}
		
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index");
		}
	}
}
