package StringHandling;

import java.util.Scanner;

public class Max_Accurance {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.next();

		int[] arr = new int[127];
		for (int i = 0; i < str.length(); i++) {
			arr[str.charAt(i)]++;
//					=arr[str.charAt(i)]+1;

		}
		int max = 0;
		char maxchar = ' ';
		boolean first = true;

		for (int i = 0; i < str.length(); i++) {
			if (arr[str.charAt(i)] > max) {
				max = arr[str.charAt(i)];
				maxchar = str.charAt(i);

			}
		}
		for (int i = 0; i < 127; i++) {
			if (arr[i] > 0) {
				if (!first) {
					System.out.println(" ");
				}
				System.out.println((char) i + "=" +arr[i]);
				first = false;
			}

		}
		System.out.println("max accurance of element is:" + maxchar);
		System.out.println("max number is:" + max);
		sc.close();

	}

}
