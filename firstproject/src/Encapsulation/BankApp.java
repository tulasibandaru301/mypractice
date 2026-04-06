package Encapsulation;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.languagefundemantals.BankAccount;

//import Encapsulation.Bank_Account.BankAccount;
//import Encapsulation.Bank_Account.InsufficientBalanceException;

	public class BankApp {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        BankAccount account = new BankAccount();

	        while (true) {
	            try {
	                System.out.println("\n1. Check Balance");
	                System.out.println("2. Deposit");
	                System.out.println("3. Withdraw");
	                System.out.println("4. Exit");
	                System.out.print("Choose option: ");

	                int choice = sc.nextInt();

	                switch (choice) {
	                    case 1:
	                        account.checkBalance();
	                        break;

	                    case 2:
	                        System.out.print("Enter deposit amount: ");
	                        double depAmount = sc.nextDouble();
	                        account.deposit(depAmount);
	                        break;

	                    case 3:
	                        System.out.print("Enter withdraw amount: ");
	                        double wdAmount = sc.nextDouble();
	                        account.withdraw(wdAmount);
	                        break;

	                    case 4:
	                        System.out.println("Thank you!");
	                        System.exit(0);

	                    default:
	                        System.out.println("Invalid choice!");
	                }

	            } catch (InputMismatchException e) {
	                System.out.println("❌ Invalid input! Please enter numbers only.");
	                sc.nextLine(); // clear buffer
	            } catch (IllegalArgumentException e) {
	                System.out.println("❌ " + e.getMessage());
//	            } 
//	            catch (InsufficientBalanceException e) {
//	                System.out.println("❌ " + e.getMessage());
//	            }
	            }
	        }
	    }
	}

