package com.Strings;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String t = sc.nextLine();
		
		if(s.length()!=t.length()) {
			 return;
		}
		 char[] arr1 = s.toCharArray();
	        char[] arr2 = t.toCharArray();
	        
	        Arrays.sort(arr1);
	        Arrays.sort(arr2);
	        
	        if(Arrays.equals(arr1,arr2)) {
	        	
	        	System.out.println("Anagram");
	        }


	       
 
	}

}
