package workshop5;
interface Swimmable{
	void swim();
}
interface Quackable{
	void quack();
}

class Duck implements Swimmable, Quackable {

    public void swim() {
        System.out.println("Swimming");
    }

    public void quack() {
        System.out.println("Quacking");
    }
}

class WoodenDuck implements Swimmable {

    public void swim() {
        System.out.println("Wooden duck swimming");
    }
}

public class Task2 {
    public static void main(String[] args) {

        Duck d1 = new Duck();
        d1.swim();
        d1.quack();

        WoodenDuck d2 = new WoodenDuck();
        d2.swim();
    }
}