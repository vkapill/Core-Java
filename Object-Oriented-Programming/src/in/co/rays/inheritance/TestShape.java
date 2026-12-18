package in.co.rays.inheritance;

public class TestShape {

	public static void main(String[] args) {

		Circle c = new Circle();

		c.setRadius(50);
		c.setColour("red");
		c.setBoderWidth(5);

		System.out.println("Radius: " + c.getRadius());
		System.out.println("color: " + c.getColour());
		System.out.println("border width: " + c.getBorderWidth());
		System.out.println("Area of circle is: " + c.area());

		System.out.println();

		Rectangle r = new Rectangle();

		r.setLength(10);
		r.setWidth(20);

		System.out.println("length of Rectangle: " + r.getLength());
		System.out.println("Width of Rectangle: " + r.getWidth());
		System.out.println("Area of Rectangle is: " + r.area());

		System.out.println();

		Triangle tr = new Triangle();

		tr.setBase(20);
		tr.setHeight(10);

		System.out.println("Height of Triagle: " + tr.getHeight());
		System.out.println("base of Triagle: " + tr.getBase());
		System.out.println("Area of Triagle: " + tr.area());
	}

}
