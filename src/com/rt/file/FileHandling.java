package com.rt.file;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling {
	
	public static void main(String[] args) throws IOException {
		
		Scanner sc= new Scanner(System.in);
		
		File f=new File("E:\\Cyber");
		
		f.mkdir();
		
		System.out.println("folder is created");
		
		File f1=new File(f,"data.txt");
		
		f1.createNewFile();
	
		System.out.println("file is created");
		
		String str =  sc.nextLine();
		
		FileWriter w=new FileWriter(f1);
		
		w.write(str);
		w.close();
		System.out.println("file writting");
		
		FileReader r=new FileReader(f1);
		
		int ch=r.read();
		
		while(ch !=-1) {
			System.out.print((char)ch);       //type casting to conver int int string or char readable format
			ch=r.read();                         //next char or int availibale for read
		}
	  
		File fd=new File(f,"report.txt");
		
		fd.createNewFile();
		
		FileWriter e=new FileWriter(fd);
		e.write(str);
		
		e.close();
		
		
		
		
	}

}
