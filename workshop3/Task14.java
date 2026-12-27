package workshop3;
class Competitor4 {
    void getFullDetails() {
        System.out.println("Competitor's detail displayed");
    }
}

class ArcheryCompetitor4 extends Competitor4 {

    void archeryTraining() {
        System.out.println("Archery training");
    }
}

class EsportsCompetitor4 extends Competitor4 {

    void getGamePlayed() {
        System.out.println("Game Played");
    }
}

public class Task14 {
    public static void main(String[] args) {
        Competitor4 c1 = new ArcheryCompetitor4();
        try {
            EsportsCompetitor4 e = (EsportsCompetitor4) c1;
            e.getGamePlayed();
        }
        catch (ClassCastException ex) {
            System.out.println("Cannot downcast");
        }
    }
}
