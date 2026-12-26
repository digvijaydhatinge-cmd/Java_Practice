package array;

public class Duplicate {
	
	public static void main(String[] args) {

		int arr[]= {22,33,44,55,22,33,66,77};
		int arr1[]= {33,44,55,22,33,66,77};
		
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr1.length; j++) {
				if(arr[i]==arr1[j]) {
					System.out.println("Duplicate element is: "+arr[i]);
				}
			}
		}
		
		
	}

}
