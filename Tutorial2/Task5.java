package Tutorial2;

public class Task5 {
	public static void main(String[] args) {
		Dog d = new Dog();
		Cat c = new Cat();
		d.name = "tofu";
		d.weight = 5;
		d.color ="White";
		d.age = 1;
		d.breed = "toy";
		d.isInDoor = true;
		
		c.name ="rara";
		c.weight=2;
		c.color="black";
		c.age =2;
		c.height = 5.6;
		
		System.out.println("Name of the dog: "+ d.name);
		System.out.println("weight of the dog: "+d.weight);
		System.out.println("Color of the dog: "+ d.color);
		System.out.println("Age of the dog: "+ d.age);
		System.out.println("breed of the dog: "+ d.breed);
		System.out.println("type of the dog: "+ d.isInDoor);
		
		System.out.println("Name of the cat: "+c.name);
		System.out.println("Weight of the cat: "+c.weight);
		System.out.println("color of the cat: "+c.color);
		System.out.println("age of the cat: "+c.age);
		System.out.println("height of the cat: "+c.height);
	}

}
