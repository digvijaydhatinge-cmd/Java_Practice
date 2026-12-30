package array;

public class GCD_LCM {
	
	public static void main(String[] args) {
		
		int a=24;
		int b=36;
		
		int gcd=1;
		
		for(int i=1; i<=a && i<=b; i++) {
			
			if(a % i == 0 && b % i == 0) {
				
				gcd=i;
			}
		}
		
		int lcm=(a*b)/gcd;
		
		System.out.println(gcd);  //gcd means greatest number between two common factors
		System.out.println(lcm);   //lcm means minimum number between two tables of given numbers
		
	}

}
