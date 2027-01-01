package com.rt;

public class SwappTwono {
	
	public static void main(String[] args) {
		
		int a=10;
		
		int b=20;
		
		System.out.println("before swapping a= "+a+" b= "+b);
		
		a=a+b; //initially a=10 and b=20 so a=30
		
		b=a-b; //b=30-20=10
		
		a=a-b;//a=30-10=20
		
		System.out.println("after swapping a= "+a+" b= "+b);
		
	}

}
