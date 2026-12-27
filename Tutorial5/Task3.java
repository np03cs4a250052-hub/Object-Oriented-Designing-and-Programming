package Tutorial5;
class Animal1 {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog1  extends Animal1 {
    @Override
    void eat() {
        System.out.println("Dog eats meat");
    }
}

public class Task3 {
    public static void main(String[] args) {
        Animal1 a = new Dog1();
        a.eat();
    }
}