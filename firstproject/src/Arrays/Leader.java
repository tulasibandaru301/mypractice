package Arrays;

import java.util.Scanner;

public class Leader {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array size:");
		int size = sc.nextInt();

		int[] arr = new int[size];

		System.out.println("Enter the elements:");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Leaders in the array are:");

		for (int i = 0; i < size; i++) {
			boolean isLeader = true;

			for (int j = i + 1; j < size; j++) {
				if (arr[i] <= arr[j]) {
					isLeader = false;
					break;
				}
			}

			if (isLeader) {
				System.out.print(arr[i] + " ");
			}
		}

		sc.close();
	}
}
