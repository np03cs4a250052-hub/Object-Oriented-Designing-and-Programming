package workshop2;
abstract class Appliance{
	void turnOn() {
		System.out.println("turned on");
	}
	abstract String operate();
} 
class WashingMachine extends Appliance{
	@Override
	String operate() {
		return "Washing machine is cleaning";
	}
}
public class Task8 {
	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine ();
		wm.turnOn();
		System.out.println(wm.operate());
	}

}
