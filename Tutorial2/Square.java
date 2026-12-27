package Tutorial2;

public class Square extends Shape {
	int length;

	Square(String color, int length){
		super(color);
		this.length=length;
	}
	
	@Override
	void printArea() {
		System.out.print("the Area of the square is "+ length*length);
	}

}
