package com.javaintro;

public class Sample {
	static int x = 301;
	float y = 5.3f;

	public void still() {

		System.out.println("y:" +y);
	}

	static void display() {
		System.out.println("x:" +x);
	}

	public static void main(String[] args) {
		Sample s = new Sample();

		s.still();
		display() ;
	}

}
