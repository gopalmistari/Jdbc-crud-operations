package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBC_PreparedStatement {
	
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/firstdb","root","your_password");
		
		
		PreparedStatement st=connection.prepareStatement("insert into student values(?,?,?,?,?)");
		st.setInt(1,0);
		st.setString(2,"MAYUR");
		st.setString(3,"MARATHE");
		st.setString(4, "BSL");
		st.setInt(5,50000);
		
		st.execute();
	
	
	}

}
