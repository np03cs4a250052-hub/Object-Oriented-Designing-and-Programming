package workshop5;
class Player {
    String name;
    Player(String name) {
        this.name = name;
    }
    void display() {
        System.out.println("Player: " + name);
    }
}
class Team {
    private Player p1;
    private Player p2;
    Team() {
        p1 = new Player("Ram");
        p2 = new Player("Shyam");
    }
    void displayPlayers() {
        p1.display();
        p2.display();
    }
}
public class Task3 {
    public static void main(String[] args) {
        Team team = new Team();
        team.displayPlayers();
        team = null;
    }
}