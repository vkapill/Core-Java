package in.co.rays.constructor;

public class TestVehicle {

	public static void main(String[] args) {
		
		System.out.println("--Car Details--");
		
		Car c = new Car("Skoda", "4 Wheeler", 2020, true);
		
		System.out.println();
		
		System.out.println("--Bike Details--");
		
		Bike b = new Bike("Hero", "Two Wheeler", 2020, "Sports");
		
	}
	
}
