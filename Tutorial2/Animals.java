package Tutorial2;

public class Animals {
	String name;
	int weight;
	String makeSound;
	Animals(String makeSound, String name, int weight) {
		this.makeSound = makeSound;
		this.name=name;
		this.weight=weight;
	}
	void makeSound() {
		System.out.println("Animal makes noise");
	}
}
