package workshop5;
class Processor {
    void display() {
        System.out.println("Processor is working");
    }
}
class Computer {
    private Processor processor;
    Computer() {
        processor = new Processor();
    }
    void start() {
        processor.display();
        System.out.println("Computer is starting");
    }
}
public class Task4 {
	  public static void main(String[] args) {
	        Computer computer = new Computer();
	        computer.start();
	    }
}
