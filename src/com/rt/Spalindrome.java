package com.rt;

import java.util.Scanner;


public class Spalindrome {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a any string");
		
		String str=sc.nextLine();
		
		String rev="";
		
		
		for(int i=str.length()-1; i>=0; i++) {
			
			rev=rev+str.charAt(i);  //Each given String take and each char store in rev variable through charAt method()
			
			
			
		}
		
		if(str.contentEquals(rev)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("not Palindrome");
		}
	}

}
