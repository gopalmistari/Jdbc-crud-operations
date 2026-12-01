package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RetrivePreparedStatement {
	
public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/firstdb","root","your_password");
		
		
		PreparedStatement st=connection.prepareStatement("select * from student");
		
		ResultSet rs=st.executeQuery();
		
		while(rs.next()) {
			//get Kartana sarv field String value madhech get karne
			
			String id=rs.getString("id");
			System.out.println("ID: "+id);
			
			String firstname=rs.getString("firstname");
			System.out.println("FirstName: "+firstname);
			
			String lastname=rs.getString("lastname");
			System.out.println("LastName: "+lastname);
			
			String city=rs.getString("city");
			System.out.println("City: "+city);
			String salary = rs.getString("salary");
			System.out.println("Salary: "+salary);
			
			System.out.println("_____________________________");
		}
	
	}

	
	
	
	
	
}
