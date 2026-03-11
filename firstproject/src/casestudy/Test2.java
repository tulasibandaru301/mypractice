package casestudy;

import java.util.Arrays;
import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number...");
		int num = sc.nextInt();
		int arr[] = new int[num];

		int totalmarks = 0;
		int i = 0;
		while (i < num) {
			arr[i] = sc.nextInt();
			i++;
		}
		int max = arr[0];
		int min = arr[0];
		System.out.println(Arrays.toString(arr));
		for (int j = 0; j < num; j++) {

			if (max < arr[j]) {
				max = arr[j];

			}
			if (min > arr[j]) {
				min = arr[j];

			}

			totalmarks += arr[j];

		}
		int avg = totalmarks / num;
		System.out.println("highest marks are:" + max);
		System.out.println("lowest marks are:" + min);
		System.out.println(avg);
	}

}
