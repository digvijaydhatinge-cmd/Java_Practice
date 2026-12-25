package array;

import java.util.Scanner;

public class StringEqual {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter 1st String");
		String str=sc.nextLine();
		
		System.out.println("enter second String");
		
		String str1=sc.nextLine();
		
		boolean isequl=true;
		
		if(str.length()!=str1.length()) {
			
			isequl=false;
		}else {
			for(int i=0; i<str.length(); i++) {
				
				if(str.charAt(i) !=str1.charAt(i)) {           //comparing string use not if it is correct then k
					                                           //it will show not equal
					isequl=false;
					
					break;
				}
			}
		}
		
		if(isequl) {
			System.out.println("string are equal");
		}else {
			System.out.println("string not equal");
		}
	}

}
