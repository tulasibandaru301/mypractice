package com.languagefundemantals;

public class BankAccount {

	public static void main(String[] args) {
		Bank b1 = new Bank();
		b1.valuescreateaccount("tulasi", 234554, "563st", 20000 );
		b1.deposit(3000);//b1.deposit(3000);
	
		b1.withdraw(2000);
		
		System.out.println("withdraw:"+ b1.withdraw(2000));
		Bank.Balanceenquiry(b1);
		
		
		
}

	public void withdraw(double wdAmount) {
	System.out.println("wdammount");
		
	}

	public void checkBalance() {
		System.out.println("wdammount");
		
	}

	public void deposit(double depAmount) {
		System.out.println("wdammount");		
	}

}
