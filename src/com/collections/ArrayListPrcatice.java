package com.collections;

import java.util.ArrayList;

public class ArrayListPrcatice {

	public static void main(String[] args) {
		ArrayList< String> arr = new ArrayList<>();
		
		/*
		 * add() Add an element get() Retrieve an element set() Update an element
		 * remove() Remove an element size() Get number of elements contains() Check
		 * whether an element exists clear() Remove all elements
		 */
		arr.add("Burger");
		arr.add("Sandwitch");
		arr.add("biryani");
		arr.add(0,"Chicken");
		
		System.out.println(arr);
		System.out.println(arr.get(1));
		System.out.println(arr.size());
		
		
	}


}
