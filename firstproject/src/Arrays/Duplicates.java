package Arrays;

import java.util.Scanner;

public class Duplicates {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);

		System.out.println("enter the arry of size:");// 6,3,6,4,5,6,6
		int size = sc.nextInt();

		int[] arr = new int[size];
		System.out.println("enter the elements:");

		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		boolean[] rep = new boolean[size];

		for (int i = 0; i < size - 1; i++) {

			if (rep[i]) {
				continue;
			}
			int count = 1;

			for (int j = i + 1; j < size; j++) {
				if (arr[i] == arr[j]) {
					count++;
					rep[j] = true;
				}
			}
			if (count > 1) {
				System.out.println(arr[i]);
			}
		}
		sc.close();
	}

}
