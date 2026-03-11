package Loops;

import java.util.Scanner;

public class Recursion {
	static int findFactor(int n) {
		
		if(n==0 || n==1) {
		return 1;
			
		}
		return n* findFactor(n-1);
	}

	public static void main(String[] args) {
System.out.println("main method started");
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();//5
		int f = findFactor(n);
		System.out.println("factorial of given number is:"+  f);
sc.close();
		

	}

}
