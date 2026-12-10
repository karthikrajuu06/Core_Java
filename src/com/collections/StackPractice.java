package com.collections;

import java.util.Stack;

public class StackPractice {

	public static void main(String[] args) {
		 
		/*
		 * LIFO - Last In First Out - Stack 
		 * FIFO - First in First Out - Queue
		 * 
		 * stack is a class in java which implements the list interface and extends the
		 * vector class and also represents the LIFO Principle
		 */

		Stack<String> str = new Stack<>();
		
		str.add("Blue");
		str.add("Red");
		str.add("Black");
		str.add("yellow");
		
		//System.out.println(str);
	    System.out.println(str.peek());
	    System.out.println(str.indexOf("Blue"));
		
	}

}
