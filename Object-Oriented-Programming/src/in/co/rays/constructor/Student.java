package in.co.rays.constructor;

public class Student extends Person {

	private int marks;

	public Student() {

		System.out.println("Student Default Constructor");

	}

	public Student(int marks, String name, int age) {
		super(name, age);

		this.marks = marks;
		System.out.println(marks);

	}
}
