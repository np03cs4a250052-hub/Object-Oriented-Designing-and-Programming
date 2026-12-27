package workshop2;

abstract class Shape{
	abstract double area();
}
class Circle extends Shape{
	int radius = 6;
	double area() {
		return Math.PI * radius * radius ;
	}
}
class Rectangle extends Shape{
	int length = 3;
	int width = 4;
	double area() {
		return length * width;
	}
}
public class Task7 {
	public static void main(String[] args) {
		Rectangle r = new Rectangle ();
		Circle c = new Circle();
		System.out.println("The area of the Rectangle is "+ r.area());
		System.out.println("The area of the Circle is "+ c.area());
	}

}
