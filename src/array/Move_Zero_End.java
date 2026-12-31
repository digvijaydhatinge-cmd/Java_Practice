package array;

import java.util.Arrays;

public class Move_Zero_End {
	
	public static void main(String[] args) {
		
		int arr[]= {1,0,2,0,4,6};
		
		int index=0;
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]!=0) {
				
				arr[index]=arr[i];
				
				index++;
			}
		}
		
		while(index<arr.length) {
			
			arr[index]=0;
			index++;
		}
		
		System.out.println("After moving zeroes to end : ");
	    System.out.println(Arrays.toString(arr));
	}

}
