package com.rt;

public class Demo {
	
	public void Check(int n) {
		
		if(n==5)System.out.println("is it five");
		else {
			System.out.println("is it hive");
		}
		
	}
	
	public static void main(String[] args) {
		
		Demo d=new Demo();
		
		for(int i=0; i<=10; i++) {
			d.Check(i);;
		}
		
		
		
		
		
	}

}
