package in.co.rays.queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class TestQueue {

	public static void main(String[] args) {
		
		Queue q = new ArrayDeque();
		
		for (char c = 'a'; c <= 'z'; c++) {
			
			q.offer(c);
			
		}
		
		System.out.println("q: " + q);
		System.out.println("this is the first element: "+ q.peek());
		
	}
	
}
