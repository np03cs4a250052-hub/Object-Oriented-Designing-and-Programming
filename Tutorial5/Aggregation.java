package Tutorial5;
class Teacher { //child
    void teach() {
        System.out.println("Teacher is teaching");
    }
}

class Department { //parent
    Teacher teacher;

    Department(Teacher teacher) {
        this.teacher = teacher;
    }
}
public class Aggregation {
	  public static void main(String[] args) {

	        Teacher t = new Teacher();
	        Department d = new Department(t);
	        t.teach();
	    }
}
