package in.co.rays.inheritance;

public class Rectangle extends Shape {

	private int length;
	private int width;
	private int area;

	public void setWidth(int width) {

		this.width = width;

	}

	public int getWidth() {

		return width;

	}

	public void setLength(int length) {

		this.length = length;

	}

	public int getLength() {

		return length;

	}

	public double area() {

		return area = length * width;

	}

}
