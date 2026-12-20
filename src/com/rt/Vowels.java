package com.rt;

public class Vowels {
	
	public static void main(String[] args) {
		
		String str="Programming";
		
		String vowels="";
		
		String consoneents="";
		
		
		for(int i=0; i<str.length(); i++) {
			
			char ch=Character.toLowerCase(str.charAt(i));
			
			if(ch>='a' && ch<='z') {
				
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
					
		          vowels=vowels+ch;
				 
			
				}else {
//					System.out.println();
					
					consoneents=consoneents+ch;
					
				}
				
			}
		}
		
		System.out.println("consonents are :"+consoneents);
		System.out.println("vowels are :"+vowels);
		
		System.out.println("vowels count :"+vowels.length());
		System.out.println("consoneents count :"+ consoneents.length());
	}

}
