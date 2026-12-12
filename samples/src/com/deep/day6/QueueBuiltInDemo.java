package com.deep.day6;

import java.util.LinkedList;
import java.util.Queue;

public class QueueBuiltInDemo {

	public static void main(String[] args) {
		Queue<String> queue = new LinkedList<String>();
		queue.offer("Asha");
		queue.offer("Bala");
		queue.offer("Chitra");
		System.out.println("Queue: " + queue);
		System.out.println("Peek (front): " + queue.peek());
		System.out.println("Queue after poll: " + queue);
	}

}