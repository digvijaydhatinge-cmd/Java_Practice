package com.rt;

public class SotrArray {
	public static void main(String[] args) {

		int[] array= {500,200,300,100,400};
		
		for(int i=0; i<array.length; i++) {        //no of passes
			
			for(int j=0; j<array.length-1-i; j++) {
				
				if(array[j] > array[j+1]) {
					
					int temp=array[j];         //array j store in temp variable and
					
					array[j]=array[j+1];     //j+1 become old is store into array [j] current
					
					array[j+1]=temp;         //j+1 becomes temp
					
					
					
				}
				
			}
		}
		System.out.println("sorted array :");
        
		for(int i:array) {
			System.out.println(i);
		}
	}
	
}


