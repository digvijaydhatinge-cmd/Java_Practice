package array;

import java.util.Scanner;
import java.util.Stack;
public class StackOperation {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
        Stack<Integer> s=new Stack<Integer>();
        
        int choice;
        
        do {
        	
        	System.out.println(" 1. Add Element");
        	System.out.println(" 2. remove Element");
        	System.out.println(" 3. peek Element");
        	System.out.println(" 4. exit");
        	System.out.println("enter your choice :");
        	
        	
        	choice=sc.nextInt();
        	
        	switch (choice) {
        	
        	case 1: System.out.println("enter element to add");
        	
        	       int n =sc.nextInt();
        	       
        	       try {
        	       
        	       s.push(n);

        	       System.out.println("after addin stack is :");
        	       }catch (Exception e) {
        	    	   System.out.println("stack is full");
        	       }
               finally{
		 	    	     System.out.println(s);
			       }
        	       break;
        	       
        	case 2:
        		try {
					s.pop();	
					
        		}catch (Exception e) {
        			System.out.println("stack is empty");
        		}finally {
					System.out.println("after removing stack is :"+ s);
				}
        		System.out.println(s);
        		
        		break;
        	
        	
        	case 3:
        		try {
        		System.out.println("checkd last1 element"+s.peek());    
        		}//peek is used for getting the top element of stack
        		
        		catch (Exception e) {
					System.out.println("stack is empty");
        		}finally {
        			System.out.println("after peek stack is :"+ s);
        		}
        	
        	case 4:
        		try {
        			
            		System.exit(0);
            		
        		}catch (Exception e) {
					System.out.println("program is terminated");
        		}
        		break;
        		
        		default:
        			System.out.println("invlid output ! ");
        		
        		
		
        	
        	}
			
		} while(true);
	
	
	
        
        
	  }
	}


