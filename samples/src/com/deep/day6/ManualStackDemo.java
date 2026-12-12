package com.deep.day6;

public class ManualStackDemo {
	static int[] stack = new int[5];
	static int top = -1;
	static void push(int value) {

		if (top == stack.length - 1) {
			System.out.println("Stack Overflow");
			return;
		}
		stack[++top] = value;
	}
	static int pop() {
		if (top == -1) {
			System.out.println("Stack Underflow");
			return -1;
		}
		return stack[top--];
	}
	static int peek() {
		return (top == -1) ? -1 : stack[top];
	}
	public static void main(String[] args) {
		push(5);
		push(10);
		push(15);
		System.out.println("Peek: " + peek());
		System.out.println("Pop: " + pop());
		System.out.println("Pop: " + pop());
		System.out.println("Peek: " + peek());

	}

}