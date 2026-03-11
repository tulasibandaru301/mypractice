package operators;

import java.util.Scanner;

public class College {

	public static void main(String[] args) {
		System.out.println("main method startred**");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your marks....");
		int marks= sc.nextInt();
		
		System.out.println("enter your attendance.......");
		double attendance = sc.nextDouble();
		
		
		
		
		if(marks >50 && marks <100 && attendance > 80 && attendance<100) {
			System.out.println(" student eligible for scholership");
			
		}else {
			System.out.println("student not eligible for scholership");
		}
		System.out.println("main method ended**");
		sc.close();
	}

}
