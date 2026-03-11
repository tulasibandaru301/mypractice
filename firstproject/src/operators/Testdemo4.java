package operators;

import java.util.Scanner;

//switch case program
public class Testdemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
	Scanner sc = new Scanner(System.in);
		
		System.out.println("enter category");
		String catg=sc.nextLine();
		
		switch(catg) {
		case "veg"->{
			System.out.println("enter item:");
			String item= sc.nextLine();
			switch(item) {
		case "tmt" ->System.out.println("tomato 1kg per 100");
		case "ptt" ->System.out.println("potato 1kg per 50");
		case "bri" ->System.out.println("brinjal 1kg per 50");
		case "drumstick" ->System.out.println("drumsticks 1kg per 100");
		default ->System.out.println("vegitables are out off stock");
		} 
		}
		case "fruits"->{
			System.out.println("enter item:");
			String item= sc.nextLine();
		switch(item){
		
		case "app" ->System.out.println("appele 1kg per 100");
		case "bnn" ->System.out.println("banana 1kg per 100");
		case "grap" ->System.out.println("graps 1kg per 90");
		case "orn" ->System.out.println("orange 1kg per 80");
		default ->System.out.println("fruits are out off stock");
			
		}
		System.out.println("main method ended");
		sc.close();
		}
		}
	}
}


