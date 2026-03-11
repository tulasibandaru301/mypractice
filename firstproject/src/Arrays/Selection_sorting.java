package Arrays;

import java.util.Arrays;

public class Selection_sorting {

	public static void main(String[] args) {
		int[] arr = { 50, 38, 49, 54, 29, 15, 20 };
		System.out.println("before  sorting");
		System.out.println(Arrays.toString(arr));
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			int minIndex = i;

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[minIndex]) {
					minIndex = j;
				}
				temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;

			}
			
		}
		System.out.println("after sorting");
		System.out.println(Arrays.toString(arr));
	}
}
