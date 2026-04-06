package StringHandling;

public class StringMethods {

	public static void main(String[] args) {
		String s1 = "Mirchi     famous      in guntur";

		String[] words = s1.split("\\s+");
		for (String word : words) {
			System.out.println(word);
		}

		String s11 = "javaissimple";
//		String[] name=s11.split("\\s");
		s11 = s11.join("\\s");
		System.out.println(s11);

//		
//		for(String names:name) {
//		System.out.println(names);
//		
//		}

		String s2 = "I like vijayawada and also like to guntur";
		s2 = s2.replaceFirst("like", "love");

		System.out.println(s2);

		String s3 = "it is a 1345 simple 1345 concept 1345 and 1345 simple way";
		s3 = s3.replace("1345", "1");
		System.out.println(s3);

		String s4 = "seryr34567";
		s4 = s4.replaceAll("\\d", "*");
		System.out.println(s4);

		String s6 = "         likitha";
		s6 = s6.trim();
		System.out.println(s6);

		String s7 = "likitha             ";
		s7 = s7.trim();
		System.out.println(s7);

		String str = "Java";

		boolean result = str.matches("Java");

		System.out.println(result); // true
	}

//		boolean s5= {0-9}{6};
//				s5=s5.matches()
}
