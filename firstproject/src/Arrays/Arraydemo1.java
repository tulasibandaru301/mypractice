package Arrays;

public class Arraydemo1 {

	public static void main(String[] args) {
		// byte [] name;

		// name = new byte[2];
		byte[] arr = new byte[2];

		arr[0] = 23;
		arr[1] = 45;

		// System.out.println(arr[0]);

		// (1)-->

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		// (or)
		
		// (2)-->
		
//		for(byte a:arr) {
//			System.out.println(a);
//		}

	}

}
//in this arrys we can use all primitive data types .
//ex:int,byte,short,long,double,char,float,double.