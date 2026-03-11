package Arrays;

public class OddandEvenSquare {

	public static void main(String[] args) {
		int[] arry= {1,4,6,3,7,8};
		for(int i=0;i<arry.length;i++) {
			if(i%2==0) {
				System.out.println(arry[i]*arry[i]);
			}else {
				System.out.println(arry[i]*2 +" ");
			}
		}

	}

}
