package com.javaintro;

public class Jvm1 {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Main Begins..!!");
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("Finished!!");
	}

}
