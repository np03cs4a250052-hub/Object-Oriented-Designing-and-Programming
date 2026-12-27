package workshop2;

public class Manager extends Employee {
	String displayDepartment;
	Manager(String displayRole, String displayInfo, String displayDepartment){
		super(displayRole, displayInfo);
		this.displayDepartment= displayDepartment;
	}
	void displayDepartment() {
		System.out.println("The departemnt has been displayed");
	}

}
