package workshop3;
class XXXCompetitor{
	private final int competitorId;
	private String Name;
	private String Level;
	private String Country;	

public int getcompetitorId() {
	return competitorId;
}
public 	XXXCompetitor(int competitorId) {
	this.competitorId = competitorId;
}
public String getName() {
	return Name;
}
public void setName(String Name) {
	this.Name = Name;
}
public String getLevel() {
	return Level;
}
public void setLevel(String Level) {
    if (Level != null &&
        (Level.equals("Beginner") ||
         Level.equals("Intermediate") ||
         Level.equals("Advanced"))) {

        this.Level = Level;
    }
    else {
    	System.out.println("Invalid level");
    }
}
public String getCountry() {
	return Country;
}
public void setCountry(String Country) {
	this.Country = Country;
}
public int getOverallScore() {
	switch (Level) {

    case "Beginner":
        return 20;

    case "Intermediate":
        return 30;

    case "Advanced":
        return 50;

    default:
    	return 0;
	}
}
}

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		XXXCompetitor x = new XXXCompetitor(3);
		x.setName("Kriti");
		x.setLevel("Beginner");
		x.setCountry("Place");
		x.setLevel("Beginner");
		
		System.out.println(x.getcompetitorId());
		System.out.println(x.getName());
		System.out.println(x.getLevel());
		System.out.println(x.getCountry());
		System.out.println(x.getOverallScore());
	}

}
