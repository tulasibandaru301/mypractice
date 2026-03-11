package Loops;

import java.util.Scanner;

public class DoWhile {

	public static void main(String[] args) {

		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a word:");

		int v = 10;

		String s1 = sc.next();
		do {
			System.out.println(s1);
			v--;

		} while (v >= 5);

		sc.close();
	}

}
