package com.oops.Inheritance;

public class Bank {

	int rate = 6;

	int getrate() {
		return rate;

	}

}

class SBI extends Bank {
	int rate = 7;

	int getrate(String symb) {
		System.out.println(rate + symb);
		return rate;
	}
}

class HDFC extends Bank {
	int rate = 8;

	int getrate(String symb) {
		System.out.println(rate + symb);
		return rate;

	}

}

class ICICI extends Bank {
	int rate = 9;

	int getrate(String symb) {
		System.out.println(rate + symb);
		return rate;

	}

}
