package com.javaintro;

public class Order {
	
	static int OrdId = 12345;
	static String OrdBy ="Tulasi";
	
	int PayId;
	String PaidBy;

	public static void main(String[] args) {
		System.out.println("Payment Successful");
		System.out.println("OrdId:" + OrdId);
		System.out.println("OrdBy:" + OrdBy);
		
		Order PH= new Order();
		PH.PayId = 9564738;
		PH.PaidBy = "Tulasi";
		
		System.out.println("PayId:" + PH.PayId);
		System.out.println("PaidBy:" + PH. PaidBy);

	}

}
