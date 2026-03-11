package Arrays;

//input:[1,3,2,5,6]
//output:4
public class Missing_element {

	public static void main(String[] args) {
		int[] arr = { 1, 3, 2, 5, 6 ,8,9,11,13};
		int min = 0;
		int max = 0;

		for (int i = 0; i < arr.length; i++) {
			if (min > arr[i]) {
				min = arr[i];

			}
			if (max < arr[i]) {
				max = arr[i];

			}
		}
		for (int i = min + 1; i < max; i++) {
			boolean np = true;
			for (int j = 0; j < arr.length; j++) {
				if (i == arr[j]) {
					np = false;
					break;
				}
			}
			if (np) {
				System.out.println(i);
			}
		}

	}

}
