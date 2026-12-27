package Tutorial5;

class Player {
    void play() {
        System.out.println("Player is playing");
    }
}

class Team {
    Player player;

    Team(Player player) {
        this.player = player;
    }
}

public class Aggregation1{
    public static void main(String[] args) {

        Player p = new Player();

        Team t = new Team(p);

        p.play();

        t = null;

        p.play();
    }
}