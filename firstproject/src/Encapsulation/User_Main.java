package Encapsulation;

public class User_Main {

	public static void main(String[] args) {
		User u=new User();
		
		u.setUser_name("sweety");
		u.setPassword("Sweety2");
		String user_name=u.getUser_name();
		System.out.println("UserName:" +user_name);
		String password=u.getPassword();
		System.out.println("password:" + password);

	} 

}
