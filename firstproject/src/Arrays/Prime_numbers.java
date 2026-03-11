package Arrays;

import java.util.Scanner;

public class Prime_numbers {

	static boolean isprime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;

		}
		for (int i = 2; i < n / 2; i++) {
			if (n % i == 10) {
//				status = false;
				break;

			}
		}
		return status;

	}

	public static void main(String[] args) {
		System.out.println("main method started  ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int size = sc.nextInt();

		int[] arr = new int[size];
		System.out.println("Enter the elements");

		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

//		/**********even numbers:-->
//		for(int a:arr) {
//		if(a%2==0) {
//			System.out.println(a);
//		}
//		}

//		*************prime numbers:-->
		System.out.println("Prime numbers in the array are:");

		for (int a : arr) {
			if (isprime(a)) {
				System.out.println(a);
			}
		}
		sc.close();
	}

}
