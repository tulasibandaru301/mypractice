package com.languagefundemantals;

public class electricitybill {
	int units = 80;
	int rate_per_unit = 10;
	static double bill;

	static double gst() {
		double gst = (3.0 / 100) *bill;
		return gst;
	}

	double gst_bill() {
		bill = units * rate_per_unit;
		double gstamount = gst();
		System.out.println(gstamount);
		double totalamount = (bill + gstamount);
		System.out.println(totalamount);

		return totalamount;
	}

	public static void main(String[] args) {
		electricitybill e1 = new electricitybill();
		e1.gst_bill();

	}

}
