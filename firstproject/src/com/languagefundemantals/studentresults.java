package com.languagefundemantals;

import java.util.Scanner;

public class studentresults {
	int telugu;
	int hindi;
	int english;
	int maths;
	int science;
	int social;

	void studentdetails(int tel, float hin, double eng, int mat, float sci, double soc) {
		double total_matks = (tel + hin + eng + mat + sci + soc);
		double average_marks = (total_matks) / 5;
		System.out.println("telugu marks:" + tel);
		System.out.println("hindi marks:" + hin);
		System.out.println("english marks:" + eng);
		System.out.println("maths marks:" + mat);
		System.out.println("science marks:" + sci);
		System.out.println("social marks:" + soc);
		System.out.println(total_matks);
		System.out.println(average_marks);

	}

	public static void main(String[] args) {
		studentresults s1 = new studentresults();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter telugu marks");
		int tel = sc.nextInt();
		System.out.println("enter hindi marks");
		float hin = sc.nextFloat();
		System.out.println("enter english marks");
		double eng = sc.nextDouble();
		System.out.println("enter maths marks");
		int mat = sc.nextInt();
		System.out.println("enter science marks");
		float sci = sc.nextFloat();
		System.out.println("enter social marks");
		double soc = sc.nextDouble();
		s1.studentdetails(tel, hin, eng, mat, sci, soc);
		sc.close();

	}

}
