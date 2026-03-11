package Arrays;

public class Twoarrs_into_Onearr {

	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr1 = { 20, 30, 40 };
		int[] arr2 = { 50, 20, 10 };
		int[] arr = new int[arr1.length + arr2.length];

		for (int i = 0; i < arr1.length; i++) {
			arr[i] = arr1[i];

		}
		for (int j = 0; j < arr2.length; j++) {

			arr[arr1.length + j] = arr2[j];

		}

		for (int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();

		int sum = 0;
		for (int a : arr) {
			sum += a;

		}

		System.out.println("the sum of arrys are:" + sum);
	}

}
