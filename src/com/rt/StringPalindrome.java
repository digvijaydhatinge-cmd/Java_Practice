package com.rt;

import java.util.Scanner;

public class StringPalindrome {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a any word");
		
		String str=sc.nextLine();
		
		String rev="";
		
		for(int i=str.length()-1; i>=0; i--) {
			
			rev=rev+str.charAt(i);
			
			
			
			
		}
		
		if(str.equalsIgnoreCase(rev)) {
			
			System.out.println("Palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
		
		
		
		
		
		
		
				
		}
		
	}


