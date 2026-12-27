package workshop2;
interface A {
	default void show() {
		System.out.println("Showing from A");
	}
}
interface B{
	default void show() {
		System.out.println("Showing from B");
	}
}
class C implements A, B{
	@Override
	public void show() {
		B.super.show();
	}
}
public class Task12 {
	public static void main(String[] args) {
		C c = new C();
		c.show();
	}
}
