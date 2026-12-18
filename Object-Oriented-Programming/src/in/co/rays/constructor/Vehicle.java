package in.co.rays.constructor;

public class Vehicle {

	private String brand;
	private String type;
	private int model;
	
	public Vehicle() {
		System.out.println("Default Constructor");
		}
	
	public Vehicle(String brand, String type, int model) {
		
		this.brand = brand;
		this.type = type;
		this.model = model;
		
		System.out.println("Brand: "+brand);
		System.out.println("Type: "+type);
		System.out.println("Model: "+model);
		}
	
	
}
