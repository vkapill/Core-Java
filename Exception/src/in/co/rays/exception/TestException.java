package in.co.rays.exception;

public class TestException {

	public static void main(String[] args) {

		int a = 2;
		int b = 0; 
		
		int[] arr = {0,2,3};
           
		try {
			
			int c = a / b;
			System.out.println(c);
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			
		}
		
		try {
			
		int result = arr[4]/arr[0];
		
		System.out.println(result);
		
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			
		}
		
		

	}

}
