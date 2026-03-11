package Patterns;

import java.util.Scanner;

public class Patterns_Practice {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter the size");
		int size=sc.nextInt();
		for(int i=1;i<size;i++) {
			for(int j=size;j>i;j--) {
				System.out.println(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}
			
		}
			System.out.println();
		
//			for(int i=1;i<=size;i++) {
//				for(int j=i;j>=1;j--) {
//					
//					System.out.print(j);
//				}
		}
//		for(int i=1;i<=size;i++) {
//			for(int j=1;j<i+1;j++) {
//				System.out.print(j);
//
//			}
//			System.out.println();
//		}
//		for(int i=1;i<=6;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}

	}


