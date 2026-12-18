package in.co.rays.polymorphism;

public class Triangle extends Shape {

	private double height;
	private double base;

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getBase() {
		return base;
	}

	public void setBase(double width) {
		this.base = width;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return 0.5 * height * base;
	}

}
