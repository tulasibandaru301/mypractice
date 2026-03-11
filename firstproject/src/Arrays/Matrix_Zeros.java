package Arrays;

import java.util.Scanner;

public class Matrix_Zeros {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the size");
	 int [][]arr=new int [3][3];
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			 arr[i][j]=sc.nextInt();
			 
			 
		 }
	 }
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			System.out.print(arr[i][j]); 
		 }
		 System.out.println();
	}
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			if(arr[i][j]==0) {
				for(int k=0;k<arr.length;k++) {
					arr[i][k]=0;
					arr[i][j]=0;
					
				}
			}
		 }
	 }
	 System.out.println("**********");
	 for(int i=0;i<arr.length;i++) {
		 for(int j=0;j<arr.length;j++) {
			System.out.print(arr[i][j]); 
		 }
		 System.out.println();
	}
}
}