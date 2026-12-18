package in.co.rays.constructor;

public class Bike extends Vehicle {

	private String bikeType;
	
	public Bike() {
		System.out.println("Bike Default Constructor");
	}
	
	public Bike(String brand, String type, int model, String bikeType) {
		super("Hero", "2 Wheeler", 2020);
		this.bikeType = bikeType;
		System.out.println("Bike Type: "+bikeType);
	}
}
