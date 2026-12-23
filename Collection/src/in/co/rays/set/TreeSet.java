package in.co.rays.set;

import java.util.HashSet;
import java.util.Set;

public enum TreeSet {

	public static void main(String[] args) {
		
		Set s = new HashSet();
		
		s.add(null);
		s.add(null);
		s.add('a');
		s.add('f');
		s.add('c');
		s.add('d');
		s.add('e');
		s.add('t');
		s.add('a');
		s.add('a');
		s.add('a');
		
		System.out.println("set: " + s);
		
	}
	
}
