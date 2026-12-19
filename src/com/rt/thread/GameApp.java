package com.rt.thread;

public class GameApp {
	
	public static void main(String[] args) {
		
		TimerThread t1=new TimerThread();
		TimerThread t2=new TimerThread();
		TimerThread t3=new TimerThread();
		
//		t1.run();
//		t2.run();                         //synchronized
//		t3.run();
//		
		
		t1.start();
		t2.start();                     //parallel execution
		t3.start();                    //non-synchronized
	}
	
}
