package StringHandling;

public class StringBuffer_Methods {

	public static void main(String[] args) {
		System.out.println("main method started");
		
//		append is the method in string buffer and we need to use add a text .
		StringBuffer sb=new StringBuffer("java is simple");
		sb.append(" Based on practice");
		System.out.println(sb);
		
//		Delete is also a method in String buffer and we need to use delete a text.
		StringBuffer sb1=new StringBuffer("java is simple");
		sb1.delete(0, 2);
		System.out.println(sb1);
		
//		insert is a method in SB and we need to use inserting into text and also numbers.
		StringBuffer sb2=new StringBuffer("Mirchi  in Guntur");
		sb2.insert(7,"famus" );
		System.out.println(sb2);
		
//		replace is a method in SB and we need to use replace the text.
		StringBuffer sb3= new StringBuffer("i love vijayawada");
		sb3.replace(2, 6, "like");
		System.out.println(sb3);
		
//		reverse
		StringBuffer sb4= new StringBuffer("vijayawada");
		sb4.reverse();
		System.out.println(sb4);
		
//		charAt is a method in SB and we can see the character at index.
		StringBuffer sb5=new StringBuffer("I am a Vcube Student");
		sb5.charAt(5);
		System.out.println(sb5.charAt(8));
		
//		Capacity is a important method in SB ,we need to use increase the capacity 
//		and the already exists the capacity is 16, and add given string=22
		StringBuffer sb6=new StringBuffer("sweety");
//		sb6.capacity();
		System.out.println(sb6.capacity());
		
//		Ensure Capacity is a method in SB and it is formula:(current_capacity*2+2)
		StringBuffer sb7= new StringBuffer("tulasisweety");
//16+7=23 u should give the number is above 23 then only it will print
		sb7.ensureCapacity(30);
		System.out.println(sb7.capacity());

		
		System.out.println("main method ended");
	}

}
