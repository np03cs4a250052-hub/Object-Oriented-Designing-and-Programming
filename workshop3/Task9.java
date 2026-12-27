package workshop3;
class Competitor{
	void getOverallScore() {
		System.out.println("Overall score");
	}
}
class ArcheryCompetitor extends Competitor{
	@Override
	void getOverallScore() {
		System.out.println("Archery overall score");
	}
	void extraTraining() {
	    System.out.println("Extra training");
	}
}
public class Task9 {
	public static void main(String[] args) {
		Competitor c= new ArcheryCompetitor();
		c.getOverallScore();
		ArcheryCompetitor a = (ArcheryCompetitor) c;
		a.extraTraining();
		//c.oneScore();
	}
}
