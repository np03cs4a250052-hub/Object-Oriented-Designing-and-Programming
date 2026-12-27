package Tutorial2;

public class GrandParents {
	public void displayGrant() {
		System.out.println("i am grand parent");
	}
}
class Parent extends GrandParents{
	public void displayParent(){
		System.out.println("i am parent");
	}
}
class child extends Parent{
	public void displayChild() {
		System.out.println("i am child");
	}
}


