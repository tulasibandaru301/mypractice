package Arrays;

import java.util.Arrays;

public class Mini_to_max_order {

	public static void main(String[] args) {
		int[]arr= {5,3,10,56,78,2};
		
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+ " ");
		}
System.out.println();
System.out.println("minimum number:" + arr[0]);
System.out.println("maximum number is:"+ arr[arr.length-1]);
	}

}
