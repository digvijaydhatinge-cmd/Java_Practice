package com.rt.thread.synchro;

 public class TV {
	
	  synchronized public void watch(String person, String channel) {
		 System.out.println(person+" "+channel);
	 
	 
	 try {
		 Thread.sleep(1000);
	 }catch(Exception e) {
		 System.out.println(e);
	 }
	 
	 System.out.println("finished wathchin Tv");

    }
 }
 
 
 
