package in.co.rays.constructor;

public class Doctor extends Person {

	private String type;

	public Doctor() {

		System.out.println("Doctor default constructor");

	}

	public Doctor(String name, String type, int age) {
		super(name, age);

		this.type = type;
		System.out.println(type);
	}
}
