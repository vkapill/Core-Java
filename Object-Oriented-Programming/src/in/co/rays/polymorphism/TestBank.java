package in.co.rays.polymorphism;

public class TestBank {

	public static void main(String[] args) {
		
		Bank[] bank = new Bank[3];
		
		bank[0] = new AxisBank();
		bank[1] = new SbiBank();
		bank[2] = new ICICIBank();
		
		for (int i = 0; i < bank.length; i++) {
			
			System.out.println(bank[i].getBank());
			System.out.println(bank[i].interestRate());
			
		}
		
	}
	
}
