package in.co.rays.abstraction;

public class Businessman extends Person implements Richman, SocialWorker {


	@Override
	public void helpToOthers() {
		// TODO Auto-generated method stub
		System.out.println("helpToOthers");
	}

	@Override
	public void earnMoney() {
		// TODO Auto-generated method stub
		System.out.println("earnMoney");
	}

	@Override
	public void donation() {
		// TODO Auto-generated method stub
		System.out.println("Donation");
	}

	@Override
	public void party() {
		// TODO Auto-generated method stub
		System.out.println("Party");
	}
	
}
