package com.javaintro;

public class Testdemo2 {
static Testdemo2 t1 = new Testdemo2();
static int a;
	static { 
		System.out.println("startic block");
		System.out.println(a);
	}
	

	{
				System.out.println(" instance block");
	}

	public static void main(String[] args) { 
		a=10;
		System.out.println("main method started");
		System.out.println(a);

	}

	
}
