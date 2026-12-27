package workshop2;

class Car extends Vehicle{
	Car(String start){
		super(start);
	}
	@Override
	void start() {
		System.out.println("Car Started");
	}

}
