package com.rt.thread.synchro;

public class Mother extends Thread{
	
	TV tv;
	
	public Mother(TV tv) {
		this.tv=tv;
	}
	
	public void run() {
		tv.watch("mother", "Serial");
	}

}
