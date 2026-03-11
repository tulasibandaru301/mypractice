package Arrays;

public class Array_2D {

	public static void main(String[] args) {
		int[][] arry = new int[3][4];
		arry[0][0] = 10;
		arry[0][1] = 20;
		arry[0][2] = 30;
		arry[0][3] = 11;

		arry[1][0] = 40;
		arry[1][1] = 50;
		arry[1][2] = 40;
		arry[1][3] = 12;

		arry[2][0] = 40;
		arry[2][1] = 30;
		arry[2][2] = 40;
		arry[2][3] = 13;

		System.out.println("original array");
		for (int i = 0; i < arry.length; i++) {
			for (int j = 0; j < arry[i].length; j++) {

				System.out.print(arry[i][j] + " |");
			}

			System.out.println();
		}
		System.out.println("aftre swapping array");
		for (int i = 0; i < arry[0].length; i++) { // rows become columns
			for (int j = 0; j < arry.length; j++) { // columns become rows
				System.out.print(arry[j][i] + " | ");
			}
			System.out.println();

		}
	}
}
