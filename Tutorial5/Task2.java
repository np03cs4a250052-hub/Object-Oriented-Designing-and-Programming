package Tutorial5;
class Animal{
	void makeSound() {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animal{
	@Override
	void makeSound() {
		System.out.println("Dog barks");
	}
}
class frog extends Animal{
	@Override
	void makeSound() {
		System.out.println("Frog quark quark");
	}
}
public class Task2 {
	public static void main(String[] args) {
		Animal a = new Animal();
		a.makeSound();
		
		a = new Dog();
		a.makeSound();
		
		a = new frog();
		a.makeSound();
	}
	
}
