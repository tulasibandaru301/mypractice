package com.javaintro;

public class Blocks {

	int mainmethod() {
		int id = 301;

		return id;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Blocks b = new Blocks();
		int result = b.mainmethod();
		System.out.println(result);
	}

	static {
		System.out.println("static block1");
	}

}
