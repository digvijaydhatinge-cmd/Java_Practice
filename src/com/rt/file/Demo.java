package com.rt.file;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Demo {
	
	public static void main(String[] args) throws IOException {
		File folder=new File("C://CYBER");
		
		folder.mkdir();
		
		File f=new File(folder, "Demo.txt");
		
		f.createNewFile();
		
		System.out.println("file created");
		
		FileWriter fl=new FileWriter(f);
		
		fl.write("hi my name is digvijay");
		
		
		fl.close();
		
		System.out.println("file write successfully");

		FileReader fr=new FileReader(f);
		
		int ch=fr.read();
		
		while(ch !=-1) {
			
			System.out.print((char)ch);
			
			ch=fr.read();
		}
		
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    
//
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//
//
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());
//	    System.out.print((char)fr.read());//-1
		
	}

}
