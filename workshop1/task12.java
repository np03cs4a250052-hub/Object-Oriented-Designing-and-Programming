package workshop1;

public class task12 {
	 double width;
	 double height;

	 public task12(double width, double height) {
		 this.width = width;
	     this.height = height;
	 }
	    
	 @Override
	 public String toString() {
		 return "Width: " + width + ", Height: " + height;
	 }
	 public static void main(String[] args) {
		 task12 r1 = new task12(10, 5);
		 System.out.println(r1);

	 }
}
