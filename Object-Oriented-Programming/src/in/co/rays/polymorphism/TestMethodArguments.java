package in.co.rays.polymorphism;

public class TestMethodArguments {

	public static void main(String[] args) {
		
		Bank[] bank = new Bank[3];
		bank[0] = new AxisBank();
		bank[1] = new ICICIBank();
        bank[2] = new SbiBank();
        
        homeLoanEnquiry(bank);
	}
	
	private static void homeLoanEnquiry(Bank[] bank1) {
		
		for (int i = 0; i < bank1.length; i++) {
			
			System.out.println(bank1[i].getBank());
			System.out.println(bank1[i].interestRate());
			System.out.println("-------------------");
			
		}
		
	}
	
}
