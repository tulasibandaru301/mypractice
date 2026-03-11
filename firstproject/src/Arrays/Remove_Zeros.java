package Arrays;

public class Remove_Zeros {
//input :[1,2,-3,4,-7,6,-9,3]
//	output:[1>-3,2>-7,4>-9,6,3]
	public static void main(String[] args) {
		int []arr ={1,2,-3,4,-7,6,-9,3};
		for(int i=0;i<arr.length;i++) {
		boolean positive=true;
		boolean neg=true;
		
		for(int j=0;j<arr.length;j++) {
			if(arr[j]!=0) {
				if(arr[j]>0 && positive) {
					System.out.print(arr[j]+" ");
					arr[j]=0;
					positive=false;
					
				}else if(arr[j]<0 && neg) {
					System.out.print(arr[j]+" ");
					arr[j]=0;
					neg=false;
				}
			}
		}
		System.out.println();
			 }
		

	}
}

