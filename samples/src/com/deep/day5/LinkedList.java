package com.deep.day5;

public class LinkedList {
	
	private Node head;
	private Node tail;
	private int length; 
	
	class Node{
		int value;
		Node next;
		
		public Node(int value) {
			super();
			this.value = value;
		}
	}
	public LinkedList(int value) {
		Node newNode  = new Node(value);
		head = newNode;
		tail = newNode;
		length = 1;
	}
	public void getHead() {
		System.out.println("Head : " + head.value);
	}
	public void getTail() {
		System.out.println("Tail : " + tail.value);
	}
	public void getLength() {
		System.out.println("Length : " + length);
	}
	public void printList() {
		Node temp = head;
		System.out.println("\n");
		getHead();
		getTail();
		getLength();
		System.out.println("Items in list :");
		while (temp != null) {
			System.out.print("--->" + temp.value + "\t");
			temp = temp.next;
		}
	}
	public static void main(String[] args) {

		LinkedList myll = new LinkedList(11);

		myll.getHead();

		myll.getTail();

		myll.getLength();

	}


}

