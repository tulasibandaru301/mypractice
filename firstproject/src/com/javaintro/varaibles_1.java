package com.javaintro;

public class varaibles_1 {
	
	static double salary = 10000;
	static double travel_allowance () {
		double  travel_allowance =(salary*0.12);
		double int_allowance=(salary*0.03);
		double tot_allowance=(travel_allowance+int_allowance);
		System.out.println(travel_allowance);
		System.out.println(int_allowance);
		System.out.println(tot_allowance);
		
		return  tot_allowance;
	}
	
	double insurance_deduction() {
		double insurance_deduction = (salary*0.02);
		System.out.println(insurance_deduction);
		return  insurance_deduction;
		
	}
	double net_salary() {
		double net_salary =salary+travel_allowance()-insurance_deduction();
		System.out.println(net_salary);
		return net_salary;
		
	}
	
	
	
public static void main(String[] args) {
	varaibles_1 v1 = new varaibles_1();
	v1.net_salary();

	}

}
