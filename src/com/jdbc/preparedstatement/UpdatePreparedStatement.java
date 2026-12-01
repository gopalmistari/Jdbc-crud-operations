package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdatePreparedStatement {
	
public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/firstdb","root","your_password");
		
		
		PreparedStatement st=connection.prepareStatement("update student set city=? where id=?");
		
		
		st.setString(1,"DELHI");
		st.setInt(2,1);
		
		st.execute();
		
		System.out.println("Updated successfully.!");
	
	
	}

}
