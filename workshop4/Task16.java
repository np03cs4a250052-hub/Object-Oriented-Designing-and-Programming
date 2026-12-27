package workshop4;

public class Task16 {
	static void divide() throws Exception{
		try {
			int output = 10 / 0;
		}
		catch(ArithmeticException e){
			throw new Exception("Error occurred while dividing numbers", e);
		}
	}
	public static void main(String[] args) {
		try {
			divide();
		}
		catch(Exception e) {
			System.out.println("Exception: " + e.getMessage());
			System.out.println("Original cause: "+ e.getCause());
		}
	}

}
