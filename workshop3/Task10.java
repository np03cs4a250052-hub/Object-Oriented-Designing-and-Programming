package workshop3;
//import java.util.ArrayList;
class Competitor2{
	void getFullDetails() {
		System.out.println("Competitor's detail displayed");
	}
}
class ArcheryCompetitor2 extends Competitor2{
	@Override
	void getFullDetails() {
		System.out.println("Archery's detail displayed");
	}
	void archeryTraining() {
        System.out.println("Archery training");
    }
}
class EsportsCompetitor2 extends Competitor2{
	@Override
	void getFullDetails() {
		System.out.println("Esports's detail displayed");
	}
	void playGame() {
        System.out.println("Playing esports game");
    }
	void getGamePlayed() {
		System.out.println("Game Played");
	}
}
class ShootingCompetitor2 extends Competitor2{
	@Override
	void getFullDetails() {
		System.out.println("Shooting's detail displayed");
	}
	void shootingPractice() {
        System.out.println("Shooting practice");
    }
}
public class Task10 {
	public static void main(String[] args) {
		/*Competitor2 c1 = new ArcheryCompetitor2();
		Competitor2 c2 = new EsportsCompetitor2();
		Competitor2 c3 = new ShootingCompetitor2();
		
		ArrayList <Competitor2> competitors = new ArrayList<>();
		competitors.add(c1);
        competitors.add(c2);
        competitors.add(c3);
        for (Competitor2 c : competitors) {

            if (c instanceof ArcheryCompetitor2) {
                ArcheryCompetitor2 a = (ArcheryCompetitor2) c;
                a.archeryTraining();
            }

            else if (c instanceof EsportsCompetitor2) {
                EsportsCompetitor2 e = (EsportsCompetitor2) c;
                e.playGame();
            }

            else if (c instanceof ShootingCompetitor2) {
                ShootingCompetitor2 s = (ShootingCompetitor2) c;
                s.shootingPractice();
            }
        }*/
		
		Competitor2 c1 = new EsportsCompetitor2();
			if(c1 instanceof EsportsCompetitor2) {
				EsportsCompetitor2 e = (EsportsCompetitor2) c1;
				e.getGamePlayed();
				
			}
	}
}
