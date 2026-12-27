package Tutorial2;

public class Person {
	String  name;
	int age;
}
	class Employee extends Person{
		int employeeId;
		public static void main(String[] args){
			
			Employee e = new Employee ();
			
			e.name= "Kriti";
			e.age=19;
			e.employeeId=12;
			
			System.out.println("name:" + e.name);
			System.out.println("age: " + e.age);
			System.out.println("employeeId: " + e.employeeId);	
			
	}

}
