package StringHandling;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a string:");
		String s1= sc.nextLine();
		
		System.out.println("Enter  a another String");
		String s2= sc.nextLine();
		
		char[] arrstr1=s1.toCharArray();
		char[] arrstr2=s2.toCharArray();
		
		Arrays.sort( arrstr1);
		Arrays.sort( arrstr2);
		
		boolean status=Arrays.equals(arrstr1,arrstr2);
		
		if(status) {
			System.out.println("the both strings are anagram");
		}else {
			System.out.println("the both strings are not a anagram");
		}
		
		
		sc.close();

	}

}
