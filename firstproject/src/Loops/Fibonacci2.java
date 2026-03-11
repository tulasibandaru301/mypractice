package Loops;

import java.util.Scanner;

public class Fibonacci2 {
	static int x = 0;
	static int y = 1;
	static int z = 0;

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");

		int n = sc.nextInt();
		for (int i = 0; i < n - 2; i++) {
			z = y + x;
			x = y;
			y = z;
			
		}
		System.out.println("fibonacci number is :" + z);
		sc.close();
	}
}
