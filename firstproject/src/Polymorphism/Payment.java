package Polymorphism;

interface Payment {
    void processPayment(double amount);
}
	
	class CreditCardPayment implements Payment {
	    public void processPayment(double amount) {
	        System.out.println("Processing Credit Card payment of Rs." + amount);
	    }
	}

	class DebitCardPayment implements Payment {
	    public void processPayment(double amount) {
	        System.out.println("Processing Debit Card payment of Rs." + amount);
	    }
	}

	class UPIPayment implements Payment {
	    public void processPayment(double amount) {
	        System.out.println("Processing UPI payment of Rs." + amount);
	    }
	}
	
	
