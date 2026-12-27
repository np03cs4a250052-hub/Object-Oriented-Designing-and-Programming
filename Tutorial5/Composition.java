package Tutorial5;
class Room {
    void display() {
        System.out.println("Room exists");
    }
}
class House {
    private Room room;
    House() {
        room = new Room();
    }
    void showRoom() {
        room.display();
    }
}
public class Composition {
	public static void main(String[] args) {
	        House h = new House();
	        h.showRoom();
	}
}