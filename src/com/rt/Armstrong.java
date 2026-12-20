package com.rt;

import java.util.Scanner;

public class Armstrong {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a number : ");
		
		int num=sc.nextInt();
		
	    int original=num;
	    
	    int sum=0;
	    
	    while(num>0) {
	    	
	    	int rem=num%10;      //give last digit
	    	
	    	sum=sum+(rem*rem*rem);    
	    	
	    	num=num/10;          //deleter last 
	    	
	    }
	    
	    if(original==sum) {
	    	
	    	System.out.println("armstrong");
	    	
	    }else {
	    	System.out.println("not armstrong");
	    }
		
		
	}

}
