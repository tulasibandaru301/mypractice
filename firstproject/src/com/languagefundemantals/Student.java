package com.languagefundemantals;

public class Student {
	int id;
	String name;
	String branch;
	int marks;
	Student(int id,String name,String branch,int marks){
		this.id =id;
		this.name =name;
		this.branch = branch;
		this.marks = marks;
		
		}
	public void show() {
		System.out.println("id:" + id);
		System.out.println("name:" + name);
		System.out.println("branch:" + branch);
		System.out.println("marks:" + marks);
		
	
	 }
	 

	public static void main(String[] args) {
		Student s1 = new Student(30 ,"tulasi","java",7);
		Student s2 = new Student( 301 ,"sweety","java",9);
		s1.show();
		
		s2.show();

		
	
		
		

	}

}
