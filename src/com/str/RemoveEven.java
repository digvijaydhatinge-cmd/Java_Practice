package com.str;

import java.util.LinkedList;

public class RemoveEven {
	
	public static void main(String[] args) {
		
		LinkedList<Integer> list=new LinkedLIst<Integer>();
		
		list.add(10);
		list.add(11);
		list.add(12);
		list.add(13);
		list.add(14);
		list.add(15);
		
		for(int i=0; i<list.size(); i++) {
			
			if(list.get(i)%2==0)
			{
				list.remove(i);
				 i--;   //goes to the next element after remove element or index 
			}			 
		}
		
		System.out.print(list);
		
		
	}
     
}   
