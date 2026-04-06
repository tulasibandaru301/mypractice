package Encapsulation;
import java.util.InputMismatchException;
import java.util.Scanner;



		

		// Custom Exception
		class InsufficientBalanceException extends Exception {
		    public InsufficientBalanceException(String message) {
		        super(message);
		    }
		}

		class BankAccount {
		    private double balance = 0;

		    // Check Balance
		    void checkBalance() {
		        System.out.println("Current Balance: Rs." + balance);
		    }

		    // Deposit
		    void deposit(double amount) throws IllegalArgumentException {
		        if (amount <= 0) {
		            throw new IllegalArgumentException("Amount must be positive!");
		        }
		        balance += amount;
		        System.out.println("Deposited: Rs." + amount);
		    }

		    // Withdraw
		    void withdraw(double amount) throws InsufficientBalanceException {
		        if (amount <= 0) {
		            throw new IllegalArgumentException("Amount must be positive!");
		        }
		        if (amount > balance) {
		            throw new InsufficientBalanceException("Not enough balance!");
		        }
		        balance -= amount;
		        System.out.println("Withdrawn: Rs." + amount);
		    }
}