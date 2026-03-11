package Loops;

import java.util.Scanner;

public class Forloopdemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc= new Scanner(System.in);
		char i =0;
		
		System.out.println("enter a number");
		char n =(char) sc.nextInt();
		
		for(i=0;i<=n;i++) {
			System.out.println("hello");
			
		}
		
	 sc.close();
	}

}
