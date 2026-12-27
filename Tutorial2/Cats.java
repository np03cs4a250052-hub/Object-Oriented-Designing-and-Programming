package Tutorial2;

public class Cats extends Animals{
	String breed;
	Cats(String makeSound, String name, int weight,String breed){
		super(makeSound, name, weight);
		this.breed = breed ;
	}
	
	
	@Override
	void makeSound() {
		super.makeSound();
		System.out.println("the cat says meow meow");
	}

}

