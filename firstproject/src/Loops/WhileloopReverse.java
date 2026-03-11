package Loops;

import java.util.Scanner;

public class WhileloopReverse {

	static int n = 0;


	public static void main(String[] args) {
		System.out.println("main method started");
		 
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");

		int n = sc.nextInt();
		int r = 0;
		int rev = 0;

		while (n != 0) {
			r=n%10;
			n=n/10;
			rev = rev *10 + r;
		}
		System.out.println("reverse of given number is:"+rev);
		sc.close();
	}
}

