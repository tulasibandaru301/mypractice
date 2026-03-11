package com.oops;

public class Setters_Getters_basics {

	public static void main(String[] args) {
		Child ch = new Child();
		
		ch.setstudentId(30);
		ch.setstudentName("sweety");
		ch.setMobileNo(7765434567l);

		ch.setEmailId("tulasibandaru301@gmail.com");

		System.out.println("Student ID: " + ch.getstudentId());
        System.out.println("Student Name: " + ch.getstudentName());
        System.out.println("Mobile No: " + ch.getMobileNo());
        System.out.println("Email ID: " + ch.getEmailId());
        }
}
