package com.oops;

abstract class Employee {
	private int empid;
	private String empname;
	private double salary;
	
	public Employee(int id,String name) {
		this.empid=empid;
		this.empname=empname;
	}
	public int getempid() {
		return empid;
	}
	public String getempname() {
		return empname;
	}
	public void setsalary(double salary) {
		this.salary=salary;
	}
	public double getsalary() {
		return salary;
	}
	

	public static void main(String[] args) {
		

	}

}
