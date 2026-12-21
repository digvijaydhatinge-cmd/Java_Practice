package com.rt;

public class ReverseString {
	
	public static void main(String[] args) {
		

		String str="programming";
		
		StringBuilder rev=new StringBuilder();
		
		
		
		for(int i=str.length()-1; i>=0; i--) {
			
			rev.append(str.charAt(i));
			
		}
		
		System.out.println(rev);
		
		
	}

}
