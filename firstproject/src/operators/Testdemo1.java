package operators;

import java.util.Scanner;

public class Testdemo1 {

	
	int a;
	int b;
	static int add(int a, int b) {
		return a+b;
		
	}	
	static int sub(int a, int b) {
			return a-b;
			
	}
	int mul(int a, int b) {
		return a*b;
	
	}
	int mod(int a, int b) {
		return a%b;
	
	}
	
	int div(int a, int b) {
		return a/b;
	
	}
	public static void main(String[] args) {
		System.out.println("Main Method started.....");
		Testdemo1 t1= new Testdemo1();
		Scanner sc= new Scanner(System.in);
		
		t1.a=sc.nextInt();
		t1.mul(t1.a, t1.b);
		System.out.println("multiplication" + (t1.a*t1.b));
		
		
		
		
		
		
		
		sc.close();
}

}
