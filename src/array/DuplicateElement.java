package array;

public class DuplicateElement {
	
	public static void main(String[] args) {
		
		int arr[]= {22,33,55,66,77};
		
		int arr1[] = {33,55,99,22};
		
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr1.length; j++) {
				
				if(arr[i] == arr[j]) {
					System.out.print("  "+arr[i]);
				}else {
					System.out.println(arr[i]);
				}
			}
		
		}
	
	}
}
