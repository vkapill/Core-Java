package in.co.rays.abstraction;

public class TestBank {

	public static void main(String[] args) {
		
		Bank[] b = new Bank[2];
		
		b[0] = new HdfcBank();
		b[1] = new UninonBank();
		
		homeLoanEnquiry(b);
		
	}

	private static void homeLoanEnquiry(Bank[] b) {
		// TODO Auto-generated method stub
		for (int i = 0; i < b.length; i++) {
			
			System.out.println(b[i].getBankName());
			System.out.println(b[i].interestRate());
			System.out.println("=========================");
			
		}
		
	}
	
}
