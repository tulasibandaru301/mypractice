package Arrays;

public class FirstPositive_firstNegative {

	public static void main(String[] args) {
		int []arr= {1,2,-3,4,-7,6,-9,3,-6,-5};
		int j=0;
		int k=0;
		
		 for(int i=0;i<arr.length;i++) {
			 int positive=0;
			 int negative=0;

			 
			 while(j<arr.length) {
				 if(arr[j]>0) {
					 
					 positive=arr[j] ;
					
					 j++;
					break; 
					 
				 }else {
				 j++ ;
				 }
			 }
			 while(k<arr.length) {
				 if(arr[k]<0) {
				 negative=arr[k];
				 k++;
				 break;
			 }else {
			 k++;
			 } 
			 }
			 if(positive!=0 || negative!=0 ) {
				 System.out.println(positive + "," + negative);
			 }
			 else {
				 break;
			 }
				 }
		
				 
			 }
		 

}
