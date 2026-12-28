package com.str;

public class Student implements Comparable<Student> {
	
	public String name;
	
	public int age;

	public Student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	public int compareTo(Student o) {
		return this.age - o.age;
	}
	
	

}
