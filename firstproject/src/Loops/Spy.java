package Loops;

import java.util.Scanner;

public class Spy {

	static int sum(int num) {
		int rem = 0;
		int sum = 0;
		for (int i = num; i > 0;) {
			rem =i % 10;
			i= i/ 10;
			sum = sum + rem;

		}
		System.out.println(sum);
		return sum;
	}

	static int product(int num) {
		int product = 1;

		int rem = 0;
		for (int i = num; i > 0;) {
			rem = i  % 10;
			i = i / 10;
			product = product * rem;

		}
		System.out.println(product);
		return product;

	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int num = sc.nextInt();

		if (sum(num) == product(num)) {
			System.out.println("the given number is spy");
		} else {
			System.out.println("the given number is not a spy");
		}
		sc.close();
	}

}
