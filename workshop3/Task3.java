package workshop3;
class Name {
	private final String firstName;
	private final String lastName;
	public Name (String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	 public String getfirstName() {
		 return firstName;
	 }
	 public String getlastName() {
		 return lastName;
	 }
	
}
public class Task3 {
	public static void main(String[] args) {
		Name n =new Name("Kriti", "Poudel");
		n.getfirstName();
		n.getlastName();
		System.out.println("First name: "+ n.getfirstName());
		System.out.println("Last name: "+ n.getlastName());
		
		
	}

}
