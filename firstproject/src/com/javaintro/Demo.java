package com.javaintro;

public class Demo {
	static int age ;
	long mobile ;	
	String name ;
	static{
		System.out.println("age:" +age);
	}
	{
		System.out.println("mobile:" + mobile);
	}
	 static void details(){
		System.out.println(age);
		
	}
	 void display() {
		 System.out.println(mobile);
		 System.out.println(name);
		 
	 }

	public static void main(String[] args) {
		
		Demo d1 = new Demo ();
		age = 22;
		d1.mobile= 3426839;
		d1.name = "sweety";
		details();
		d1.display();
		
		
	}
}
