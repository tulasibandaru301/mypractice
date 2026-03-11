package Loops;

import java.util.Scanner;

 public class FactorsDemo1 {
	 static void factor(int n) {
	
		System.out.println("factor of "+ n+ " are");
		for(int i=1;i<=n/2 ;i++) {
		if(n % i == 0)
		System.out.println(i+" ");
	}
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		
		factor(n);
		sc.close();
			
		}
 	
	
 }

