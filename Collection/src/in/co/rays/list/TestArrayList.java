package in.co.rays.list;

import java.util.ArrayList;
import java.util.List;

public class TestArrayList {

	public static void main(String[] args) {

		List s = new ArrayList();

		s.add(0, 10);
		s.add(1, 2);
		s.add(2, "Ram");
		s.add(3, "shyam");
		s.add(4, 4.6);
		s.add(5, null);

		for (Object obj : s) {

			if (obj instanceof String) {

				System.out.println(obj);

			}
		}
	}
}
