package Arrays;

public class Minimum_Maximum {

	public static void main(String[] args) {
		int[]show= {5,2,3,6,8,10};
			//index{0 1 2 3 4 5}
		int min=show[0];
		int max=show[0];//i=0,0<5=true;i=1,1<2=true;
		for(int i=0;i<show.length;i++) {
			if(show[i]<min) {
				min=show[i];
				
			}
			if(show[i]>max) {
				max=show[i];
				
			}
		}
		System.out.println(min);
		System.out.println(max);
	}

}
