package Arrays;

import java.util.Arrays;

public class Even_sqr_odd_cube_1d {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 3 ,9};
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] % 2 == 0) {
				arr[i] *= arr[i];
			} else {
				arr[i] = arr[i] * arr[i] * arr[i];
			}
		}

		System.out.println(Arrays.toString(arr));
	}

}
