package array;

public class MergeArray {
	
	public static void main(String[] args) {
		int[] ar1= {28,93,29};
		
		int[] ar2= {82,38,83};
		
		int[] ar3=new int[ar1.length+ar2.length];  //new int means these should create new int array in memory
		
		for(int i=0; i<ar1.length; i++) {
			
			ar3[i]=ar1[i];               //copy 1st array into 3rd
		}
		
		for(int i=0; i<ar2.length; i++) {
			
			ar3[ar1.length+i]=ar2[i];        //secod array copy into 3rd
		}
		
		for(int i=0; i<ar3.length; i++) {
			System.out.print(ar3[i]+" ");
			
		}
	}

}
