package operators;

import java.util.Scanner;

public class WeekDay1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a numbers");
		int num =sc.nextInt();
		switch(num) {
		case 1 ->{
			System.out.println("Monday");
			System.out.println("monday is lazy day");
		}
		case 2 ->{
			System.out.println("tuesday");
			System.out.println("tuesday is working day");
		}
		case 3 ->{
			System.out.println("wednesday");
			System.out.println("wednesday is chicken day");
		}
		case 4 ->{
			System.out.println("thursday");
			System.out.println("thursday is working day");
		}
		case 5 ->{
			System.out.println("friday");
			System.out.println("friday is tension day");
		}case 6 ->{
			System.out.println("satuerday");
			System.out.println("satuerday is exam day");
		}
		case 7 ->{
			System.out.println("sunday");
			System.out.println("sunday is fun day");
		}
		default->{
		System.out.println("invalid");
		
		
		sc.close();
		}
	}

	}
}
