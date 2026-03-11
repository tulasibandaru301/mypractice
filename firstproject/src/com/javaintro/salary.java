package com.javaintro;

public class salary {
	Double monthly_salary = 5000.0;
	
	Double dl_allow() {
		Double dl_allowance=(monthly_salary*0.08);
		System.out.println("dl_allowance:"+ dl_allowance);
		return dl_allowance; 
	}
	Double pf_ded(){
		Double pf_ded=(monthly_salary*0.04);
		System.out.println("pf_ded:"+ pf_ded);
		return pf_ded;
	}
	
	Double cgst_ded(Double toatalMonthly_salary) {
		Double cgst_ded= (toatalMonthly_salary*0.02);
		System.out.println("cgst_ded:"+cgst_ded);
		return cgst_ded;
	}
	
	void net_annual_salaryCal() {
		Double toatalMonthly_salary =(monthly_salary+dl_allow())-pf_ded();
		
		Double annualSalary =( toatalMonthly_salary*12)-cgst_ded(toatalMonthly_salary);
		System.out.println("Annual Salary : "+ annualSalary);
	}
	
	
		public static void main(String[] args) {
		salary s=new salary();
		s.net_annual_salaryCal();
	}

}
