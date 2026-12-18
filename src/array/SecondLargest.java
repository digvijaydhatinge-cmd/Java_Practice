package com.rt.array;

public class SecondLargest {
	
	public static void main(String[] args) {
		
		int ar[]= {10,20,30,60,40};
		
		int second=Integer.MIN_VALUE;
		int max=Integer.MIN_VALUE;
		
		for(int i=0; i<ar.length; i++) {
			
			if(ar[i] > max) {
				
				second=max;
				
				max=ar[i];
			}
		else if(ar[i] > second && ar[i] !=max) {
			
			second=ar[i];
		}
		}
		
		System.out.println(second);
		
				
		}
	

}
