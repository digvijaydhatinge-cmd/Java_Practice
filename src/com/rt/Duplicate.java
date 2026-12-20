package com.rt;

public class Duplicate {
	
	public static void main(String[] args) {
		
		int[] arr= {22,33,44,22,55,77,66,66};
		
		for(int i=0; i<arr.length; i++) {
			
			for(int j=i+1; j<arr.length; j++) {
				
				if(arr[i] == arr[j]) {
					System.out.println(arr[i]);
					
					break;
				}
			}
		}
	}

}
