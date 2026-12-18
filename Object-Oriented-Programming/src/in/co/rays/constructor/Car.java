package in.co.rays.constructor;

public class Car extends Vehicle {

	private boolean hasAc;

	public Car() {
		System.out.println("Car Default Constructor");
	}

	public Car(String brand, String type, int model, boolean hasAc) {
        super("Skoda", "4 Wheeler", 2020);
		this.hasAc = hasAc;
		System.out.println("AC: "+hasAc);
		
	}

}
