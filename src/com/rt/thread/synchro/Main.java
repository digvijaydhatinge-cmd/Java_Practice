package com.rt.thread.synchro;

public class Main {
	
	public static void main(String[] args) {
		
		TV tv=new TV();
		
		Father f=new Father(tv);
		
		Mother m=new Mother(tv);
			
		Son s=new Son(tv);
		
		f.start();
		m.start();
		s.start();
		
	}

}
