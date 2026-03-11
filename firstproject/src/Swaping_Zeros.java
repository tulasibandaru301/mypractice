import java.util.Arrays;

public class Swaping_Zeros {

	public static void main(String[] args) {
		int []arr= {1,0,2,3,0,5};
		  //index //0 1 2 3 4 5
		int pos=0;
		
		int start=0;
		int end=arr.length;
		
		
		for(int i=start;i<end;i++) {
			if(arr[i]!=0) {
				arr[pos]=arr[i];
				pos++;
			}
			}

		while (pos < arr.length) {
			arr[pos] = 0;
			pos++;
		}
		System.out.println(Arrays.toString(arr));
		}
	

	}


