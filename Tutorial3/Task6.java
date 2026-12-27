package Tutorial3;
class Competitor1{
	void Compete() {
		System.out.println("Competing");
	}
}
class Runner extends Competitor1 {
	void Compete() {
		System.out.println("Runner is Competing");
	}
	void Run() {
		System.out.println("Running");
	}
}
public class Task6 {
	public static void main(String[] args) {
		Competitor1 c1 = new Competitor1();
		c1.Compete();
		
		try {
			Runner r = (Runner) c1;
			r.Run();
		}
		catch(ClassCastException e){
			System.out.println("Can't downcast to runner");
		}
	}

}
