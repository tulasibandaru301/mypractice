package Arrays;

public class Add_sumvalue {

	public static void main(String[] args) {
		int []arr= {12,34,54,67};
		
		int i;
		for( i=0;i<arr.length;i++) {
		  int n=arr[i];
		  int rem;
			int sum=0;
		  while(n!=0) {
			  rem=n%10;
			  n=n/10;
			  sum = sum+rem;
			  
		  }
		String result=arr[i]+ ""+sum;
		System.out.println(result);
		  
		}
	}

}
