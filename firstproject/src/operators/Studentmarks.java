package operators;

import java.util.Scanner;


public class Studentmarks {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter telugu marks");
		int tel=sc.nextInt();
		System.out.println("enter hindi marks");
		int hin=sc.nextInt();
		
		System.out.println("enter english marks");
		int eng=sc.nextInt();
		
		System.out.println("enter maths marks");
		int mat=sc.nextInt();
		
		System.out.println("enter science marks");
		int sci=sc.nextInt();
		
		System.out.println("enter social marks");
		int soc=sc.nextInt();
		int totalmarks= tel + hin + eng + mat + sci + soc;
		System.out.println(totalmarks);
		int avgmarks=totalmarks/6;
		
		System.out.println(avgmarks);
		if(totalmarks<=600 && totalmarks>=540) {
			System.out.println("grade A+");
		}
		else if(totalmarks<=450 && totalmarks>=539) {
			System.out.println("grade A");
		}
		else if(totalmarks<= 360 && totalmarks>=449) {
			System.out.println("grade B");
	   }
	   
		else if(totalmarks<=270 && totalmarks>=359) {
		    System.out.println("grade C");
		}
		
		else if(totalmarks>0 && totalmarks<270){
			System.out.println("grade Fail");
		
			
		}
		else {
			System.out.println("Invalid Marks!!");
		}
sc.close();
	}

}
