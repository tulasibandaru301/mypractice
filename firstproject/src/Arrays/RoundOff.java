package Arrays;

public class RoundOff {

	public static void main(String[] args) {
		int []arr = {28,30,55 ,26,69,52};
		for(int i=0;i<arr.length;i++) {
			int num=arr[i];
			int rem=num%10;
			if(rem>5) {
				arr[i]+=10-rem;
				
			}else {
			arr[i]-=rem;
			}
			System.out.println(arr[i]);
		}
	}

}
