package Arrays;

import java.util.Scanner;

public class Matrix_Prime_Replace {
	
	private static boolean isprime(int i) {
		
		if(i==0 ||i==1) {
			return false;
			
		}
		for(int j=2;j<i;j++) {
			while(i%j==0) {
				return false;
			}
		}
		return true;
		 
	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the size");
	 int [][]arr=new int [3][3];
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			 arr[i][j]=sc.nextInt();
			 
			 
		 }
		 
	 }
//	 display
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			 System.out.print(arr[i][j]+ " ");
		 }
		 System.out.println();
	}
	 int PrimeNum=2;
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr[i].length;j++) {
			if(isprime(i+j)) {
				while(!isprime(PrimeNum)) {
					PrimeNum++;
				}
				arr[i][j]=PrimeNum;
				PrimeNum++;
			}
		 } 
	 }for(int i=0;i<arr.length;i++) {
			 for(int j=0;j<arr.length;j++) {
				 System.out.print(arr[i][j]+ " ");
			 }
			 System.out.println();
	 
	 
	 }
	}
	 
	 
	 
	 
}
