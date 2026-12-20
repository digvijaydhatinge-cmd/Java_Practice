package com.rt;

import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        
        int n=sc.nextInt();
        
        int add=0;
        
        	
        	if(n < 2) {
        		System.out.println("not prime");
        	}else {
        		
        		for(int i=2; i<n; i++) {
        			
        			if(n % i==0) {
        				add++;
        				break;
        			}
        		}
        		
        		
        	}
        	
        	if(add==0) {
        		System.out.println("prime");
        	}else {
        		System.out.println("not prime");
        	}
        	
        	
        	
        }
        	
        
        
      
      
    
}