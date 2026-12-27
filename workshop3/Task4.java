package workshop3;
class XXXCompetitor1{
	private String Name;
	private int Score1;
	private int Score2;

	public XXXCompetitor1(String Name, int Score1, int Score2) {
		setName(Name);
		this.Score1 = Score1;
		this.Score2 = Score2;
	}
	public String getName() {
		return Name;
	}
	public void setName(String Name) {
		this.Name = Name;
	}
	public double getOverallScore() {
		return (Score1 + Score2)/ 2.0;
	}
}
class BeginnerCompetitor extends XXXCompetitor1{
	public BeginnerCompetitor(String name, int score1, int score2) {
		super(name, score1, score2);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore();
	}
}
class IntermediateCompetitor extends XXXCompetitor1{
	public IntermediateCompetitor(String name, int score1, int score2) {
		super(name, score1, score2);
		// TODO Auto-generated constructor stub
	}

	@Override 
	public double getOverallScore() {
		return super.getOverallScore();
		}
}
class AdvancedCompetitor extends XXXCompetitor1{
	public AdvancedCompetitor(String name, int score1, int score2) {
		super(name, score1, score2);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore();
	}
}
public class Task4 {
	public static void main(String[] args) {
		//BeginnerCompetitor B = new BeginnerCompetitor("Kriti", 70, 80);
		//IntermediateCompetitor I = new IntermediateCompetitor("Anup", 60, 78);
		//AdvancedCompetitor A = new AdvancedCompetitor ("Rash", 90, 80 );
		//System.out.println("Beginner: " + B.getOverallScore());
		//System.out.println("Intermediate: " + I.getOverallScore());
		//System.out.println("Advance :" + A.getOverallScore());
		
		XXXCompetitor1 c = new AdvancedCompetitor("munu", 60, 80);
	
		System.out.println(c.getOverallScore());
	}

}

