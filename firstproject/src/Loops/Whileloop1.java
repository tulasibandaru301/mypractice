package Loops;

import java.util.Scanner;

public class Whileloop1 {
	static int n = 0;
	static int r = 0;
	static int sum = 0;
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("please enter a number");
		int n=sc.nextInt();
		
		while(n!=0) {
			r=n%10;
			n=n/10;
			sum = sum +r;
		}
		System.out.println("sum of given number  is: "+sum);
	sc.close();
	}

}
