package workshop2;
interface Runnable{
	 void run();
}
class Car3 implements Runnable{
	@Override
	public void run(){
		System.out.println("the car is running");
	}
}
public class Task9 {
	public static void main(String[] args) {
		Car3 c = new Car3();
		c.run();
	}

}
