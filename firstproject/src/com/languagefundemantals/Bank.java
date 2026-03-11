package com.languagefundemantals;

public class Bank {
	String account_hd_name;
	long account_number;
	String passoword;
	double balance;
	 void valuescreateaccount(String name, long accno,String pwd, double bal) {
		this.account_hd_name="name";
		this.account_number=accno;
		this.passoword="pwd";
		this.balance=bal;
		}
	 void deposit(double amount) {
		
		balance = balance + amount;
		System.out.println("deposite:"+ balance);
		
		}
  double withdraw(double amount) {
	
		 balance = balance - amount;
		 return balance;
		 
	 }
  static void  Balanceenquiry(Bank acc) {
	  System.out.println(acc.balance);
	  
  }
	public static void main(String[] args) {
		System.out.println("main method started...........");
		
	}

}
