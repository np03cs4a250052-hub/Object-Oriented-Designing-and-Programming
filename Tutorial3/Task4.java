package Tutorial3;
class Competitor2{
	void showDetails() {
		System.out.println("Details Showed");
	}
}
class Runner1 extends Competitor2{
	@Override
	void showDetails() {
		System.out.println("Showing runner's details");
	}
}

public class Task4 {
	public static void main(String[] args) {
		Runner1 r = new Runner1();
		Competitor2 c= new Competitor2();
		c.showDetails();
		r.showDetails();
	}
}
