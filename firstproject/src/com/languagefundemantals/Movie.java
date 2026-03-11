package com.languagefundemantals;

public class Movie {

	String Hero;
	String Heroine;
	double budget;
	String moviename;

	Movie() {
		this("prabhas");
		System.out.println("No arg constructor called  !!");

	}

	Movie(String Hero) {
		this(Hero, "kajal");
		System.out.println("one arg constructor called  !!");

	}

	Movie(String Hero, String Heroine) {
		this(Hero, Heroine, 20000000.0);
		System.out.println("Two arg constructor called  !!");

	}

	Movie(String Hero,String Heroine,double budget){
//		this(Hero, Heroine,budget,"Darling");
		System.out.println("Three arg constructor called  !!");
		this(Hero, Heroine,budget,"Darling");

	}

	Movie(String Hero, String Heroine, double budget, String moviename) {
		this.Hero = Hero;
		this.Heroine = Heroine;
		this.budget = budget;
		this.moviename = moviename;

	}

	public static void main(String[] args) {
		Movie m1 = new Movie();
		m1.display();

	}
	void display() {
		System.out.println("Hero Name:" +  Hero);
		System.out.println("Heroine Name:" +  Heroine);
		System.out.println("budget is :" +  budget);
		System.out.println("moviename:" +  moviename);
		
	}

}
