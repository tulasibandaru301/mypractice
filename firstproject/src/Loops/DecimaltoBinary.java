package Loops;

import java.util.Scanner;

public class DecimaltoBinary {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the decimal number");

		int num = sc.nextInt();
		int rem = 0;

		String ss = "";

		while (num != 0) {
			rem = num % 2;
			num = num / 2;
			ss = rem + ss;
		}
		System.out.println(ss);
		sc.close();
	}

}
