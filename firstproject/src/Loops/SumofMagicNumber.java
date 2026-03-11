package Loops;

import java.util.Scanner;

public class SumofMagicNumber {

	static int magicnumber(int num) {
		int rem = 0;
		int sum = 0;
		int tem = sum;

		while (num != 0) {
			rem = num % 10;
			num = num / 10;
			tem = tem + rem;

		}
		if (tem > 9) {
			return magicnumber(tem);
		}
		else {
			if(tem==1) {
				System.out.println("it is a magic number");
			}else {
				System.out.println("it is not a magic number");
			}
			return tem;
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");

		int num = sc.nextInt();

		System.out.println(magicnumber(num));
		sc.close();
	}

}
