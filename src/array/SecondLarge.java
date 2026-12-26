package array;

public class SecondLarge {
	
	public static void main(String[] args) {
		
		int arr[]= {22,33,44,55,22,33,66,77};
		int largest=arr[0];
		int secondLargest=Integer.MIN_VALUE; //it take min value like negative start from there
	
		for(int i=1; i<arr.length; i++) {
			
			if(arr[i]>largest) {
				
				largest=arr[i];
			}
		
		}
		System.out.println("Largest number in the array is: "+largest);
		
		for(int i=1; i<arr.length; i++) {
			if(arr[i]>largest) {
				secondLargest=largest;
				largest=arr[i];
			} 
			else if(arr[i]>secondLargest && arr[i] !=largest) {
				secondLargest=arr[i];
			}
		}
		System.out.println("Second Largest Number is :"+secondLargest);
		
	}

}
