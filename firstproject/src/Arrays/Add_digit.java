package Arrays;

public class Add_digit {

//	input:{1,12,15,133,2}
//	output:{11,122,152,1333,21}
	public static void main(String[] args) {
		int []arr= {1,12,15,133,2};
		
		
		for(int i=0;i<arr.length;i++) {
			int count =0;
			int tem=arr[i];
		
			while(tem>0) {
				tem=tem/10;
				count++;
				
			}
			arr[i]=arr[i]*10+count;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		}
}
		
		

	


