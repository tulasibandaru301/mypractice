package Loops;

import java.util.Scanner;

public class BinarytoDecimal {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a binary number");
		String num=sc.next();

		int t = Integer.parseInt(num);
		int rem = 0;
		int res = 0;
		int power = 1;
		while (t != 0) {
			rem = t % 10;
			t = t / 10;
			res = res + rem * power;
			power = power * 2;

		}
		System.out.println(res);
		
		sc.close();
	}

}
