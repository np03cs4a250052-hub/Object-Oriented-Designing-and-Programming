package Tutorial3;

class Competitor{
	void Shooter() {
		System.out.println("Shooting");
	}
}
class Specific extends Competitor{
	@Override
	void Shooter() {
		System.out.println("Shooting the target");
	}
	void displayGunType() {
		System.out.println("AK47");
	}
	
}
public class Task5 {
	public static void main(String[] args) {
		Competitor c = new Specific();
		c.Shooter();
		
		if (c instanceof Specific) {
			Specific s = (Specific) c;
			s.displayGunType();
		}
		
	}

}
