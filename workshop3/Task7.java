package workshop3;
class CompetitionRules{
	final void DisplayRules() {
		System.out.println("Competition rules displayed");
	}
}
class Rule1 extends CompetitionRules{
	//@Override
	//void DisplayRules() {
		//System.out.println("Rule 1 displayed");
	//}
}
public class Task7 {
	public static void main(String[] args) {
		CompetitionRules cr = new CompetitionRules();
		cr.DisplayRules();
		
		Rule1 r = new Rule1();
		r.DisplayRules();
	}

}
