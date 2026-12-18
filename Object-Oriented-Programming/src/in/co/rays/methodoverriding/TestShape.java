package in.co.rays.methodoverriding;

public class TestShape {

	public static void main(String[] args) {

		Shape s = new Shape();

		s.area();

		Circle c = new Circle();
		
		c.setRadius(20);
		c.area();

		Rectangle r = new Rectangle();
        
		r.setHeight(20);
		r.setWidth(15);
		r.area();
    }
}
