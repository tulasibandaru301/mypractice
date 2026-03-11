package operators;

public class Unarydemo2 {

	public static void main(String[] args) {
		int a= 2;
		int b= 3;
		int result = a++ -(--b)+(--a)*(++b)+(a--)-(b--);
		System.out.println("a result"+  a);
		System.out.println("b result"+  b);
		System.out.println( result);
		
	}

}
