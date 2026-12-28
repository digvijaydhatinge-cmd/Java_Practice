package com.str;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
	
	public static void main(String[] args) {
		
		ArrayList<Student> students = new ArrayList<>();
		
		students.add(new Student("Alice", 22));
		students.add(new Student("Bob", 20));
		students.add(new Student("Charlie", 21));
		
	
		Collections.sort(students);
		
		for(Student student : students) {
			System.out.println(student.name + " - " + student.age);
		}
	}

}
