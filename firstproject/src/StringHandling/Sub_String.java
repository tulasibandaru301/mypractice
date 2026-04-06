package StringHandling;

public class Sub_String {

	public static void main(String[] args) {
//		sub sequence returns CharSequence 
		
		String str2="likithasweety";
		CharSequence arr2=str2.subSequence(4, 8);
		System.out.println(arr2);
		
//		valueof()--> int,double,char,return string.valueof()
		
		int num=34567;
		String s=String.valueOf(num);
	    System.out.println(s);
	    
		double d=22.34;
		String s1=String.valueOf(d);
		System.out.println(s1);
		
		char ch='s';
		String s2=String.valueOf(ch);
		System.out.println(s2);
		
		
	
		

	}

}
