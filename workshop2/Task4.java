package workshop2;

public interface Flyable {
	void fly();
		
	}
class Bird implements Flyable{
	public void fly() {
		System.out.println("this flys");
	}
}
class Animal1{
	String eat;
	void eat() {
		System.out.println("the animal eats");
	}
}
class Eagle extends Animal1 implements Flyable{
	public void fly() {
		System.out.println("the eagle flys");
	}
	public void eat() {
		System.out.println("the eagle eats");
	}
}
public class Task4 {
public static void main(String[] args) {
	Eagle e = new Eagle();
	e.eat();
	e.fly();
	}
}
