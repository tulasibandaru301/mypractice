package Arrays;

import java.util.Random;
import java.util.Scanner;

public class Random_Number {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc = new Scanner(System.in);
		Random r=new Random();
		int rand = r.nextInt(2,8);
		
	
	int attempts=0;
	
	while(attempts<3) {
		System.out.println("enter the guess number in between 2 and 8:");
		int choice=sc.nextInt();
		attempts++;
	
		
		if(choice == rand) {
			System.out.println("congratulations");
			
			break;
			
		}else if(attempts>2){
			System.out.println("Sorry try again");
			continue;
			
		}
		
		else if(choice>rand) {
			System.out.println("your guess is greater than the given number");
		}
		else{
			System.out.println("your guess is less than the given number");
		}
		
	}
	sc.close();
	}
}
