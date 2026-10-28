package com.DSA;

public class LinearSearch {

	public static void main(String[] args) {

		int arr[] = {18,23,44,55,67};
		int target = 67;
		int index = -1;
		
		for(int i  =0;i<arr.length;i++) {
			
			if(arr[i]==target) {
				
				index = i;
				break;
			}
		}
		System.out.println(index);

	}

}
