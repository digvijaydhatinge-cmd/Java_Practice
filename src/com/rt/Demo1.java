package com.rt;

import java.util.Scanner;

public class Demo1 {
	
	public static void main(String[] args) {
		
		
		Scanner ss=new Scanner(System.in);
		
		System.out.println("enter your name first");
		
		String name=ss.nextLine();
		
		System.out.println("enter your age here");
		
		int age=ss.nextInt();
		
		Demo1.display(name, age);

		
		
	}
	
	static void display(String name ,int age) {
		
		System.out.println("Employee name is : "+name);
		
		System.out.println("Employee age is : "+age);
	}

}
