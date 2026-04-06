package StringHandling;

public class String_convert_int {

	public static void main(String[] args) {
		String str = "123t";
		try {
			
			int num = Integer.parseInt(str);
			System.out.println(num);
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
//		substring returns String
		String str1="likithasweety";
		String arr=str1.substring(6); 
		System.out.println(arr);
		String arr3=str1.substring(2, 5);
		System.out.println(arr3);
		
	}
}