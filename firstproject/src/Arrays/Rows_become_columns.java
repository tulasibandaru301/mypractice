package Arrays;

public class Rows_become_columns {

	public static void main(String[] args) {
		int[][] size1 = { { 2, 3, 4 }, { 5, 6, 7 } };
		System.out.println("original array");
		for (int i = 0; i < size1.length; i++) {
			for (int j = 0; j < size1[i].length; j++) {

				System.out.print(size1[i][j] + " |");
			}

			System.out.println();
		}
		System.out.println("aftre swapping array");
		for (int i = 0; i < size1[0].length; i++) { // rows become columns
			for (int j = 0; j < size1.length; j++) { // columns become rows
				System.out.print(size1[j][i] + " | ");
			}
			System.out.println();

		}
	}


	}


