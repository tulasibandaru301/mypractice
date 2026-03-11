package com.javaintro;

public class show {

	int rollno;
	String name;
	long marks;
	boolean ispassed;
	void display() {
		rollno =32;
		name ="sweety";
		marks=10;
		ispassed=true;
		System.out.println(rollno);
		System.out.println(name);
		System.out.println(marks);
		System.out.println(ispassed);
		
	}
	public static void main(String[] args) {
		show s = new show();
		s.display();
	}

}
