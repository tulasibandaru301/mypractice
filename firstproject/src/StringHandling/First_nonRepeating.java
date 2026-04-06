package StringHandling;

public class First_nonRepeating {

	public static void main(String[] args) {
		System.out.println("First non-reapiting character is:");
		String str="SWISS";
		
		for(int i=0;i<str.length();i++) {
		int	count=0;
		for(int j=0;j<str.length();j++) {
			
			
			if(str.charAt(i)==str.charAt(j)) {
				count++;
		}
		
		}
		if(count==1) {
			System.out.println(str.charAt(i));
//			break;
		}
			
		
			
		}

	   

	}

	}


