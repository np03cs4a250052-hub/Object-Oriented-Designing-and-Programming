package workshop2;

class Employee extends Person {
	String displayRole;
	Employee(String displayInfo, String displayRole){
		super(displayInfo);
		this.displayRole = displayRole;
		
	}
	void displayRole() {
		System.out.println("The role has been displayed");
	}

}

