package workshop2;

public class Task2 {
	public static void main(String[] args) {
		Person p = new Person("displayInfo");
		Employee e = new Employee("displayInfo", "displayRole");
		Manager m = new Manager("displayInfo", "displayRole", "displayDepartment");
		
		p.displayInfo();
		e.displayRole();
		m.displayDepartment();
		
	}

}
