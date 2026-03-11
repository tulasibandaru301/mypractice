package Loops;

import java.util.Scanner;

public class Swap {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);

		int a = 10;
		int b = 20;

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("enter a number");
		int num = sc.nextInt();
		System.out.println(a);
		System.out.println(b);
		System.out.println(num);
sc.close();
	}

}
