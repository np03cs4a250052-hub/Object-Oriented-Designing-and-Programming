package workshop2;
class Vehicle2{
	void start() {
		System.out.println("started");
	}
}
class Car2 extends Vehicle2{
	@Override
	void start() {
		super.start();
		System.out.println("Car started");
	}
}
public class Task6 {
	public static void main(String[] args) {
		Car2 car = new Car2();
		car.start();
	}
}
