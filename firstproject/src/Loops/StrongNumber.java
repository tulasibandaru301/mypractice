package Loops;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		System.out.println("main method started");
		int r = 0;
		int sum = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");

		int num = sc.nextInt();
		int temp=num;
		while (num != 0) {
			int fact=1;
			r = num % 10;
			num = num / 10;
			for(int i=r;i>=1;i--) {
				fact=fact*i;
			}
			
			sum = sum + fact;
		}
		if(sum==temp) {
		System.out.println("given number is strong");
		}
		else {
			System.out.println("given number is not a strong");
		}
		sc.close();
	}




	}


