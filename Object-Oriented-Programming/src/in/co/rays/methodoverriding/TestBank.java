package in.co.rays.methodoverriding;

public class TestBank {

	public static void main(String[] args) {
		
		
		Bank S = new Sbi();
		Bank A = new AxisBank();
		
		
		
		System.out.println(S.getInterestRate());
		System.out.println(A.getInterestRate());
		
	}
	
}
