package in.co.rays.constructor;

public class Circle extends Shape {

	private int radius;

	public Circle(String colour, int borderWidth, int radius) {

		super(colour, borderWidth);
		this.radius = radius;
		System.out.println(radius);
	}
}
