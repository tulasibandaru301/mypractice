package casestudy;

public class student {
	static String college_name;
	static int student_id;
	static String student_name;
	static String course;
	static int count=0;
	static {
		college_name="ABC Engineering college";
		student_id= 1000;
		System.out.println("college initialized");
	}
	{
		System.out.println("New student object created");
		student_id=student_id++;
		count++;
	}
	student(String student_name,String course ){
		this.student_name=student_name;
		this.course=course;
		
	}
	void display_details() {
		System.out.println(college_name);
		System.out.println(student_id);
		System.out.println(student_name);
		System.out.println(course);
		
	}
	
	public static void main(String[] args) {
		student s1=new student("likitha","java");
		s1.display_details();
		System.out.println("total number of student:"+count );
	}
	

}
