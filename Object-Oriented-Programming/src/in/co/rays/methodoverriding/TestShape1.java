package in.co.rays.methodoverriding;

public class TestShape1 {

	public static void main(String[] args) {

		Shape s = new Circle();
		Circle c = (Circle) s;
		
		c.setRadius(10);
		c.getRadius();
		
		s.area();
    }
}
