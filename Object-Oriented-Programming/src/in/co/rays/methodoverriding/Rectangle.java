package in.co.rays.methodoverriding;

public class Rectangle extends Shape {

	private int height;
	private int width;

	public void setHeight(int height) {

		this.height = height;

	}

	public int getHeight() {

		return height;

	}

	public void setWidth(int width) {

		this.width = width;

	}

	public int getWidth() {

		return width;

	}

	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area of Rectangle: " + height * width);
	}
}
