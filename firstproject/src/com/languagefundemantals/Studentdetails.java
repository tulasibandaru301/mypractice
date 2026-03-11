package com.languagefundemantals;

public class Studentdetails {
	
	int Rollno;
	String Name;
	String Branch;
	
	
	Studentdetails(int Rollno , String Name){
		System.out.println("one arg constructor called  ");
		this.Rollno= Rollno;
		this.Name = Name;
	}
	
	Studentdetails(Studentdetails s1 , String Branch ){
		System.out.println("Two arg constructor called  ");
		this.Rollno= s1.Rollno;
		this.Name = s1.Name;
		this.Branch=Branch;
	}
	

	public static void main(String[] args) {
		Studentdetails  s1= new Studentdetails(10, "Sweety");
		s1.Display();
		
		Studentdetails  s2= new Studentdetails(s1, "BSC");
		s2.Display();
		
	}
	void Display() {
		System.out.println("Roll NO :" + Rollno);
		System.out.println("Name:" + Name);
		System.out.println("Branch:"+ Branch);
	}

}

