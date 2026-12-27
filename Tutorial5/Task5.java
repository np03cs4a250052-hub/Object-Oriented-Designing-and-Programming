package Tutorial5;
interface Inputdevice{
	void type();
}
class Keyboard implements Inputdevice{
	public void type() {
		System.out.println("Typing");
	}
}
class Computer{
	Inputdevice Device;
	Computer(Inputdevice Device){
		this.Device = Device;
	}
	void start() {
		Device.type();
	}

}
public class Task5 {
	public static void main(String[] args) {
		Inputdevice Keyboard = new Keyboard();
		Computer c = new Computer(Keyboard);
		c.start();
	}

}
