package Loops;

import java.util.Scanner;

public class PerfectNumber {
	static boolean isperfect(int n) {
		
		boolean show=false;
		
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			
			if(n%i==0) {
				System.out.println(i);
				sum= sum+i;
			}
		}
		
		if(sum ==n) {
			show=true;
			System.out.println("perfect mumber is :" +n);
		}
		
		if(show) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
		return show;
	}
		
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		
		isperfect(n);
		sc.close();
	}
}


