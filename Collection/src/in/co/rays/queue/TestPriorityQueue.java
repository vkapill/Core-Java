package in.co.rays.queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class TestPriorityQueue {

	public static void main(String[] args) {
		
		Queue q = new PriorityQueue();
		
		q.add(230);
		q.add(90);
		q.add(77);
		q.add(80);
		
		System.out.println(q);
		System.out.println(q.poll());
		
	}
	
}
