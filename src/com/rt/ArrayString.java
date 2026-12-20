package com.rt;

public class ArrayString {
	
	public static void main(String[] args) {
		
		String[] str= {"om", "javed","om"};
		
		for(int i=0; i<str.length; i++) {
			for(int j=i+1; i<str.length; i++) {
				
				if(str[i].equals(str[j])){
					System.out.println(str[i]);
					break;
				}
			}
		}
		
		
	}	

}
