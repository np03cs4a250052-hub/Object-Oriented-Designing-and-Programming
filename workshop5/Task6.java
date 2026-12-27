package workshop5;
class Engine {
    void display() {
        System.out.println("Engine is working");
    }
}
class Car {
    private Engine engine;
    Car(Engine engine) {
        this.engine = engine;
    }
    void start() {
        engine.display();
        System.out.println("Car is starting");
    }
}
public class Task6 {
	public static void main(String[] args) {
        Engine engine = new Engine();
        Car car = new Car(engine);
        car.start();
        car = null;
        System.out.println("After removing Car:");
        engine.display();
    }
}
