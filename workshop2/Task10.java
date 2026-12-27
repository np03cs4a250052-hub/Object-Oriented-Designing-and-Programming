package workshop2;
interface Swimable{
	void swim();
}
interface Flyable1{
	void fly();
}
class Duck implements Flyable1, Swimable{
	@Override
	public void swim() {
		System.out.println("Duck can swim");
	}
	@Override
	public void fly() {
		System.out.println("Duck can't fly");
		}
}
public class Task10 {
	public static void main(String[] args) {
		Duck d = new Duck();
		d.fly();
		d.swim();
	}

}
