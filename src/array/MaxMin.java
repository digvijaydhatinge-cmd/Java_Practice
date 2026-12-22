package array;

public class MaxMin {
	
	
	public static void main(String[] args) {
		
	
	int arr[]= {182,38,383,88,1,83,999};
	
	int max=arr[0];
	int min=arr[0];
	
	for(int i=0; i<arr.length; i++) {
		
		if(arr[i] > max) {
			
			max=arr[i];
		}
		
		if(arr[i] < min) {
			
			min=arr[i];
			
			
		}
	}
	
	System.out.println("Max value :"+max);
	System.out.println("Min value :"+min);

	}
}
