package com.rt.thread;

public class TimerThread extends Thread {
	
	@Override
	public void run() {
		
		
		for(int i=1; i<=10; i++) {
			System.out.println("timer" +i);
		}try {
			Thread.sleep(1000);
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	

}
