package com.javaintro;

public class Demo1 {
	int id = 3;
	String name = "sweety";
	long phnum = 98765432345l;
	double weight = 45;
	float height = 5.3f;
	boolean femail=true;
	
	public void  method1(){
		System.out.println("id:" + id);
		System.out.println("name:" +name);
		System.out.println("phnum:" + phnum);
		System.out.println("weight:" + weight);
		System.out.println("height:" + height);
		System.out.println("gender:" + femail );

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Demo1 D2 = new Demo1();
		
		D2.method1();
		
	}

	
	}


