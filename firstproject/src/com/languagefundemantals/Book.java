package com.languagefundemantals;
//constuctors
public class Book {
	String Bookname;
	double price;

	Book(String Bookname, double price) {
		System.out.println("two arg consrtuctor called");
		this.Bookname = Bookname;
		this.price = price;

	}

}

class Author extends Book {
	String Authorname;
	String Authorplace;

	Author(String Bookname, double price, String Authorname, String Authorplace) {
		super(Bookname, price);
		
		this.Authorname=Authorname;
		this.Authorplace=Authorplace;
	}


	public static void main(String[] args) {

		Author b1 = new Author("NENU", 500.0,"Sweety" ,"Vijayawada");
		b1.display();
	}

	void display() {
		System.out.println("Bookname:" + Bookname);
		System.out.println("price:" + price);
		System.out.println("Authorname:" + Authorname);
		System.out.println("Authorplace:" + Authorplace);

	}

}
