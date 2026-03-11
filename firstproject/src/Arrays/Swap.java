package Arrays;

public class Swap {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		int[] arr= {4,5,34,6,78,56};
//		for(int i=arr.length-1;i>=0;i--) {
//			System.out.println(arr[i]);
//		}
		int start=0;
		int end=arr.length-1;
		int tem=0;
	
while(start < end) {
	tem=arr[start];
	arr[start]=arr[end];
	arr[end]=tem;
	

start++;
end--;
}
for(int i=0;i<arr.length;i++) {
	System.out.println(arr[i]);
}
//	System.out.println(arr[i]);
	}
}
