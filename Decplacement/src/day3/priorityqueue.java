package day3;
import java.util.*;

public class priorityqueue {

	public static void main(String[] args) {
		PriorityQueue<Integer>pq = new PriorityQueue<>();
		pq.add(30);
		pq.add(10);
		pq.add(50);
		pq.add(20);
		pq.add(40);
		System.out.println("ppp  " + pq.peek());
		
//      DELETION OF VALUE		
		
		pq.remove(20);
		System.out.println(pq);
		
//      		

	}

}
