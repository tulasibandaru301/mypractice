package Loops;
import java.util.Scanner;

public class FactorialNumber {

	static int findFact(int n) {
		int fact = 1;
		for(int i=n;i>=1;i--) {
			fact =fact*i;
	}
	return fact;
	}
	
	public static void main(String[] args) {
		
		System.out.println("main method started");
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int f = findFact( n);
		System.out.println("factorial of given number is:"+  f);
sc.close();
	}

}
