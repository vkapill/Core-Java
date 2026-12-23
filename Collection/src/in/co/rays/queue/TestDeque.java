package in.co.rays.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class TestDeque {

	public static void main(String[] args) {
		
		Deque d = new ArrayDeque();
		
		d.offer("ram");
		d.offer("shyam");
		d.offer(78);
		
		System.out.println(d.remove());
		System.out.println(d);
		
	}
	
}
