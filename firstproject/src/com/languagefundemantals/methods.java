package com.languagefundemantals;

import java.util.Scanner;

public class methods {

	static int getaddition(int f, int g) {
		int addition = (f + g);

		return addition;
	}

	static int getsubtraction(int h, int i) {
		int subtraction = (getaddition(h, i) - i);

		return subtraction;
	}

	static int getmultiplication(int a, int b) {
		int multiplication = (getsubtraction(a ,b)-b);

		return multiplication;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter values:");

		int a = sc.nextInt();
		int b = sc.nextInt();

		System.out.println("addition of two values :" + getaddition(a, b));

		System.out.println("subtraction of two values:" + getsubtraction(a, b));
		System.out.println("subtraction of two values:" + getmultiplication(a, b));

		sc.close();

	}

}
