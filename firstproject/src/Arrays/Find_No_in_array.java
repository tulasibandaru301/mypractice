package Arrays;
import java.util.Scanner;

public class Find_No_in_array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int size=sc.nextInt();
		
		System.out.println("enter the elements");
		int[]arry=new int[size];
		
		
		for(int i=0;i<size;i++) {
			arry[i]=sc.nextInt();
			
		}
		int target=sc.nextInt();
		int count=0;
		for(int i=0;i<arry.length;i++) {
			while(arry[i]!=0) {
				int rem=arry[i]%10;
				if(rem==target) {
					count++;
				
				}
				arry[i]=arry[i]/10;
				
				
			}
			
		}
		System.out.println(count);
		sc.close();
	}

}
