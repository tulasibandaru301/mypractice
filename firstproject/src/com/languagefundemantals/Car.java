package com.languagefundemantals;
//constuctors
class Vehicle {
	int RegisterationNumber;
	int Price;

	public Vehicle(int registerationNumber, int price) {
		this.RegisterationNumber = registerationNumber;
		this.Price = price;
	}

	public Vehicle(int registerationNumber, Vehicle c1) {
		this.RegisterationNumber = registerationNumber;
		this.Price = c1.Price;
	}

}

public class Car extends Vehicle {
	String Model;
	String OwnerName;

	public Car(int RegisterationNumber, int Price, String Model, String OwnerName) {
		super(RegisterationNumber, Price);
		this.Model = Model;
		this.OwnerName = OwnerName;
	}

	public Car(int RegisterationNumber, Car c1, String OwnerName) {
		super(RegisterationNumber, c1);
		this.Model = c1.Model;
		this.OwnerName = OwnerName;
	}

	void show() {
		System.out.println("RegisterationNumber:" + RegisterationNumber);
		System.out.println("Price:" + Price);
		System.out.println("Model:" + Model);
		System.out.println("OwnerName:" + OwnerName);
		System.out.println("---------------------------------");

	}

	public static void main(String[] args) {
		Car c1 = new Car(4567, 1500000, "Thar", "Sambasivasivarao");
		c1.show();

		Car c2 = new Car(1238, c1, "Chalapathirao");
		c2.show();

	}

}
