package Polymorphism;

public class Payment_onlineshopping {

		    public static void main(String[] args) {
		        
		        Payment p; 

		        p = new CreditCardPayment();
		        p.processPayment(1000);

		        p = new DebitCardPayment();
		        p.processPayment(2000);

		        p = new UPIPayment();
		        p.processPayment(500);
		    }
		}
		
		
	
