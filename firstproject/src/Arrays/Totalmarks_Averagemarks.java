package Arrays;

public class Totalmarks_Averagemarks {

	public static void main(String[] args) {
		int marks[] = { 70, 40, 60, 77, 88, 89 };
		int totalmarks = 0;
		int avg = 0;
		for (int i = 0; i < marks.length; i++) {

			totalmarks = marks[i] + totalmarks;
			avg = totalmarks / marks.length;

		}
		System.out.println("total marks is:" + totalmarks);
		System.out.println("average marks is:" + avg);
	}

}
