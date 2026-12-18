package in.co.rays.methodoverriding;

public class AxisBank extends Bank {

	public  String getName() {
		
		return "Axis Bank";
		
	}
	
	@Override
	public double getInterestRate() {
		// TODO Auto-generated method stub
		return 12;
	}
	
}
