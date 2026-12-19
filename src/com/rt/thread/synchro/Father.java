package com.rt.thread.synchro;

public class Father extends Thread{
	
	TV tv;
	
	public Father(TV tv) {
		
		this.tv=tv;
	}
	
	public void run() {
		
		tv.watch("father", "sports");
		
	}

}
