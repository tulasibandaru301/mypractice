package StringHandling;

import java.util.Scanner;

public class VowelsinString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		
		
		String[] s2 =s1.split("\\s");
		for(int i=0;i<s2.length;i++) {
			char first=Character.toLowerCase(s2[i].charAt(0));
			if(first=='a' || first=='e' || first=='i' || first=='o' || first=='u') {
				System.out.println(s2[i]);
			}
		}
		
		sc.close();
	}

}
