package array;

public class FindMissing {
	
	
	public static void main(String[] args) {
		
		
		int[] arr= {2,3,4,5,6,7};
		
	    int n = 7;
		
		int total=n*(n+1)/2;               //total /2 start from 1 sequenetillay thats why take 1 and take last digit as n to find the missing number
		
		int sum=0;
		
		for(int i=0; i<arr.length; i++) {
			
			sum=sum+arr[i];
			
		}
		

		int missing =total-sum;
		
		System.out.println(missing);
		
		
		
		
		
		
	}

}
