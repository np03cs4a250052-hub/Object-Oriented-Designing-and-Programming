package workshop4;

public class Task4 {
	public static void main(String[] args) {
		try {
			int result = 10/0;
			
			int arr[] =  {10, 20, 30};
			System.out.println(arr[5]);
			
			String name = null;
			System.out.println(name.length());
		}
		catch(ArithmeticException e) {
			System.out.println("ArithemeticException , cannot divide by zero");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index exception, invalid array index");
		}
		catch(NullPointerException e) {
			System.out.println("null pointer expection, cannot acess null objcect");
		}
	}
}
