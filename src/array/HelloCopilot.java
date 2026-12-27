package array;

public class HelloCopilot {
	
	// Write a Java program to find the largest number in an array
 	public static void main(String[] args) {
		
		int arr[]= {22,33,44,55,22,33,66,77};
		int largest=arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		
		System.out.println("Largest number in the array is: "+largest);
		
	}
}	
