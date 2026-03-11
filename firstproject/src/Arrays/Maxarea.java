package Arrays;

public class Maxarea {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 1, 5, 6, 4, 8, 7 };
		int max = 0;

		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] <= arr[j]) {
					count++;

				} else {
					break;
				}
			}
			for (int k = i - 1; k >= 0; k--) {
				if (arr[i] <= arr[k]) {
					count++;

				} else {
					break;

				}
			}
			int s = arr[i] * count;
			System.out.println(s);
			if (s > max) {
				max = s;

			}
		}

		System.out.println("maximum number:" + max);
	}

}
