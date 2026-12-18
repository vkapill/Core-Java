package in.co.rays.methodoverriding;

public class Sbi extends Bank {

	public String getName() {
		
		return "SBI";
		}
	 @Override
	public double getInterestRate() {
		// TODO Auto-generated method stub
		return 11.5;
	}
	
}
