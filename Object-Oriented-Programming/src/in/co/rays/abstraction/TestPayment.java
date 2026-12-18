package in.co.rays.abstraction;

public class TestPayment {

	public static void main(String[] args) {
	
	Payment p = new CashPayment();
	p.Payment();
	
	Payment p1 = new OnlinePayment();
	p1.Payment();
	
	}
}
