package com.javaintro;

public class Data {

	byte data;
	short count;
	int age;
	long mobile;
	float height;
	double salary;
	char name;
	boolean female;
	public static void main(String[] args) {
		
		Data d=new Data();
		d.data= 32;
		d.count = 6;
		d.age=22;
		d.mobile=23455678;
		d.height=5.3f;
		d.salary= 900000;
		d.name='S'; 
		d.female = true;
		System.out.println("data:" +d.data);
		System.out.println("count:" +d.count);
		System.out.println("age:"  +d.age);
		System.out.println("mobile:" +d.mobile);
		System.out.println("height:"  +d.height);
		System.out.println("salary:" + d.salary);
		System.out.println("name:" +d.name);
		System.out.println("gender:" +d.female);
		
		
		
		
		
		
	}

}
