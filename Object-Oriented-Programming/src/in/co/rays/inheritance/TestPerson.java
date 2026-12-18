package in.co.rays.inheritance;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {

	public static void main(String[] args) throws ParseException {

		Businessmen bs = new Businessmen();

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		bs.setName("Atul");
		bs.setAddress("indore");
		bs.setDateOfBirth(sdf.parse("16-08-2001"));
		bs.setIncome(125000);

		System.out.println("Name: " + bs.getName());
		System.out.println("Address: " + bs.getAddress());
		System.out.println("Date of Birth: " + sdf.format(bs.getDateOfBirth()));
		System.out.println("Income: " + bs.getIncome());

		System.out.println();

		Doctor d = new Doctor();

		d.setName("Suren");
		d.setAddress("mumbai");
		d.setDateOfBirth(sdf.parse("19-03-2000"));
		d.setRegistrationNo("43344");

		System.out.println("name: " + d.getName());
		System.out.println("Address: " + d.getAddress());
		System.out.println("Date of Birth: " + sdf.format(d.getDateOfBirth()));
		System.out.println("Registration no: " + d.getRegistrationNo());

		System.out.println();

		Student st = new Student();

		st.setName("nihal");
		st.setAddress("indore");
		st.setDateOfBirth(sdf.parse("06-04-2007"));
		st.setMarks(74);

		System.out.println("Name: " + st.getName());
		System.out.println("Address: " + st.getAddress());
		System.out.println("Date of Birth: " + sdf.format(st.getDateOfBirth()));
		System.out.println("Marks: " + st.getMarks());
	}

}
