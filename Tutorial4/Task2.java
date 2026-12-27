package Tutorial4;
public class Task2 {
	public static void main(String[] args) {
		divide();
	}
	public static void divide() {
		try {
			int output1 = 10/0;
		}
		catch (Exception e) {
			System.out.println(e.getClass().getName());
		}
	}
}
