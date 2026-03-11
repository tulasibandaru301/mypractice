package Loops;

public class Primenumbers {
	static boolean isprime(int n) {
		boolean status=true;
		
		if(n==0 || n==1) {
			return false;
		}
			
		for(int i=2; i<=n; i++) {
			if(n%1 == 0) {
				status =false;
				break;	
			}
		}
		
		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		for(int i=0;i<=50;i++) {
			
			if(isprime(i)) {
				System.out.println(i+" ");
				
			}
		}
	}

}
