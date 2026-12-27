package Tutorial2;

public class Rectangle extends Shape {
	int length;
	int width;
	
	Rectangle(String color, int length, int width){
		super(color);
		this.length = length;
		this.width = width;
	}
	
	@Override
	void printArea() {
		System.out.println("the area of the rectangle is "+ (length*width));
	}
}
   