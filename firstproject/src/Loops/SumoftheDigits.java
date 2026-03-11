package Loops;

import java.util.Scanner;

public class SumoftheDigits {
	

	public static void main(String[] args) {
		System.out.println("main method started");

		int rem = 0;
		int sum = 0;
		int temp = sum;

		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		System.out.println("enter a number");

		while (num > 0) {
			rem = num % 10;
			num = num / 10;
			temp = temp + rem;

		}
		System.out.println("sum of given number is:" + temp);
		sc.close();
	}

}
