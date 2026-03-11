package casestudy;

import java.util.Scanner;

public class Loan {

	
		static Scanner sc = new Scanner(System.in);

		String getCustomerName() {
			System.out.println("Enter your full name");
			String Name = sc.nextLine();
			return Name;
		}

//		int getcust_id() {
//			int cust_id = sc.nextInt();
//			System.out.println("Enter customer id");
//			return cust_id;
//
//		}

		double getsalary() {
			System.out.println("enter your salary");
			double salary = sc.nextDouble();
			return salary;
		}

		int getcustomerage() {
			System.out.println("Enter your age");
			int age = sc.nextInt();
			return age;

		}

		int getcustomercibil() {
			System.out.println("Enter your cibil score");
			int cibil = sc.nextInt();
			return cibil;

		}

		double getROI() {

			return 9.5;

		}

	}


