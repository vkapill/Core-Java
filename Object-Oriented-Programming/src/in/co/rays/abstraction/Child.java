package in.co.rays.abstraction;

public class Child implements Father , Mother{

	@Override
	public void motherProfession() {
		// TODO Auto-generated method stub
		System.out.println("HouseWife");
		
	}

	@Override
	public void motherHobby() {
		// TODO Auto-generated method stub
		System.out.println("cooking");
	}

	@Override
	public void fatherProfession() {
		// TODO Auto-generated method stub
		System.out.println("work");
	}

	@Override
	public void fatherHobby() {
		// TODO Auto-generated method stub
		System.out.println("tv");
		
	}

	
	
}
