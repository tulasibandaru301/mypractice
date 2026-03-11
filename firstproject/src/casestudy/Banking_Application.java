package casestudy;

//import java.util.Scanner;

public class Banking_Application extends Loan {

	

	public static void main(String[] args) {
		System.out.println("loan banking application");
		
		Banking_Application l1 = new Banking_Application();
		
		String CustomerName = l1.getCustomerName();
//		int id = l1.getcust_id();
		double salary = l1.getsalary();
		int age = l1.getcustomerage();
		int cibil = l1.getcustomercibil();
		
		if (salary > 600000 && cibil > 750 && age > 25 ) {
			
			System.out.println("congratulations you loan got approved");
			System.out.println("your loan rate of intrest:" + l1.getROI());
		} else {
			System.out.println("sorry your loan got regected");
		}

		System.out.println(CustomerName);

	}

}
