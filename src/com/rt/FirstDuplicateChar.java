package com.rt;

import java.util.Scanner;

public class FirstDuplicateChar {
	
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the string :");
		
		String str=sc.nextLine();
		
		for(int i=0; i<str.length(); i++) {
			
			for(int j=i+1; j<str.length(); j++) {
				
				if(str.charAt(i)==str.charAt(j)) {
					
					System.out.println("first duplicate character is : "+str.charAt(i));
					
//					break;       //it finds the duplicate character and break the loop
					
					return;      //it will terminate the program after finding the first duplicate character
				}
				
			}
		}
		
		

	}

}
