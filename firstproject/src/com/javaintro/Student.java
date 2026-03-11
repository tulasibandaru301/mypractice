package com.javaintro;

public class Student {
	int id;
	String name;
	long mobile;
	
	void details(){
		System.out.println(id);
		System.out.println(name);
		System.out.println(mobile);
		
	}
	public static void main(String[] args) {
		
		display();
		}
	static void display() {
		Student s = new Student();
		s.id = 32;
		s.name = "sweety";
		s.mobile = 1234568956;
		s.details();
		
	}

}
