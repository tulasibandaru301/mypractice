package com.oops;

import java.util.Scanner;

abstract class Employee1 {
	private int eid;
	private String ename;
	private int sal;

	abstract void calsal();

	void setEid(int eid) {
		this.eid = eid;
	}

	int getEid() {
		return eid;
	}

	void setEname(String ename) {
		this.ename = ename;
	}

	String getEname() {
		return ename;
	}

	void setSalary(int sal) {
		this.setSal(sal);
	}

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}
}

class Parttime extends Employee1 {
	int hours;
	int rate;

	void setHours(int hours) {
		this.hours = hours;
	}

	int getHours() {
		return hours;
	}

	void setRate(int rate) {
		this.rate = rate;
	}

	@Override
	void calsal() {
		int s = hours * rate;
		setSalary(s);

	}

}

class Fulltime extends Employee1 {
	int hours;
	int rate;

	void setHours(int hours) {
		this.hours = hours;
	}

	int getHours() {
		return hours;
	}

	void setRate(int rate) {
		this.rate = rate;
	}

	int getRate() {
		return rate;
	}

	@Override
	void calsal() {
		int s = hours * rate;
		setSalary(s);

	}
}

	public class Employee2 {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Employee management System");
			System.out.println("enter id:");
			int eid = sc.nextInt();
			System.out.println("enter a name");
			String ename = sc.next();
			System.out.println("1.partime\n2.fulltime ");
			int choice = sc.nextInt();
			Employee1 e;
			if (choice == 1) {
				System.out.println("part time employee!!!!!!!!!");
				e = new Parttime();
				System.out.println("enter hours:");
				((Parttime) e).setHours(sc.nextInt());
				System.out.println("enter cost per hour:");
				((Parttime) e).setRate(sc.nextInt());
			} else {
				System.out.println("full time employee!!!!!!!!");
				e = new Fulltime();
				System.out.println("enter hours:");
				((Fulltime) e).setHours(sc.nextInt());
				System.out.println("enter cost per hour:");
				((Fulltime) e).setRate(sc.nextInt());

			}
			e.setEid(eid);
			e.setEname(ename);
			e.calsal();

			System.out.println("Employee Id:" + e.getEid());
			System.out.println("Employe Name:" + e.getEname());
			System.out.println("Salary:" + e.getSal());
			sc.close();
		}
	}

