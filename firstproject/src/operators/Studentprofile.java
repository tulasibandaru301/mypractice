package operators;

import java.util.Scanner;

public class Studentprofile {

	public static void main(String[] args) {
		System.out.println("main methid started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Student Name");

		String name = sc.nextLine();

		System.out.println("enter mailid");
		String mailid = sc.nextLine();

		System.out.println("enter qualification");
		String qualification = sc.nextLine();

		System.out.println("ressume name");
		String resume = sc.nextLine();

		if (!name.isEmpty() && !mailid.isEmpty() && !qualification.isEmpty()) {
            System.out.println("Eligible for job ✅");

		} 
		else {
			System.out.println("not eligible for job");
			sc.close();
		}
	}

}
