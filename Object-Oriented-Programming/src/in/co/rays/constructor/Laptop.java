package in.co.rays.constructor;

public class Laptop {

	private String brand;
	private String ram;
	private double price;

	public Laptop() {
		System.out.println("Default Constructor");
	}

	public Laptop(String brand, String ram, double price) {

		this.brand = brand;
		this.ram = ram;
		this.price = price;

		System.out.println("Brand: " + brand);
		System.out.println("ram: " + ram);
		System.out.println("Price: " + price);
	}
}
