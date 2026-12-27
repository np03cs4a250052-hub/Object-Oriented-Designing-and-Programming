package Tutorial5;
class Student{
	String name;
	int age;
	
	Student (String name, int age){
		this.name = name;
		this.age = age;
	}
}
class DisplayStudent{
	void display(Student s) {
		System.out.println("Name: " + s.name);
		System.out.println("Age: " + s.age);
	}
}
class SaveToFile{
	void saveToFile(Student s) {
		System.out.println("Record saved to file");
	}
}
public class Task1 {
	public static void main(String[] args) {
		Student s = new Student("Kriti", 18);
		DisplayStudent d = new DisplayStudent();
		d.display(s);
		
		SaveToFile sf = new SaveToFile ();
		sf.saveToFile(s);
	}

}
