package array;

public class GCD_LCM {
	
	public static void main(String[] args) {
		
		int a=22;
		int b=44;//ex: factor of 22=1,2,11,22 and factor of 44=1,2,4,11,22,44 so gcd=22 and lcm=44	
		
		int gcd=1;
		
		for(int i=1; i<=a && i<=b; i++) {
			
			if(a%i==0 && b%i==0) {
				
				gcd=i;
				
			}
			
		}
		
		int lcm=(a*b)/gcd;  //22*44/22=44	 
		
		System.out.println(gcd);
		System.out.println(lcm);
	}

}
