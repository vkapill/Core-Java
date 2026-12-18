package in.co.rays.constructor;

public class Person {
	
	private String name;
	private int age;

	public Person() {
		
		System.out.println("Person Default Constructor");
		
	}
	
	public Person(String name , int age) {
		
		this.age = age;
		this.name = name;
		System.out.println(name);
		System.out.println(age);
		
	}
	
	
}
