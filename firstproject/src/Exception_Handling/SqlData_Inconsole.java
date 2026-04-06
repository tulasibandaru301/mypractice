package Exception_Handling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlData_Inconsole {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//	1)	Loading the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class loaded succesfully ");

//	2)  Establish the connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/b69", "root", "root");
		System.out.println(" establish the Connections successfully");

//	3) Create the statements
		Statement st = con.createStatement();
		System.out.println("Statement created");

//	4) create result set
//		ResultSet rs = st.executeQuery("select * from product1");
//		while (rs.next()) {
//			System.out.println(rs.getInt(1));
//			System.out.println(rs.getString(2));
//			System.out.println(rs.getInt(3));
//			System.out.println(rs.getString(4));
//			System.out.println("----------------------");
//		(i) update
			st.executeUpdate("update product1 set product_name ='sweety' where product_id=101");
			System.out.println("updated successfully");
			
			
//			5) close connections
			con.close();
			
		}

	
		
}


