package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeletePreparedStatement {
	
public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/firstdb","root","your_password");
		
		
		PreparedStatement st=connection.prepareStatement("delete from student where id=?");
		
			//position(1) and table chi id(3)
		st.setInt(1,3);
		st.execute();
		
		System.out.println("Deleted successfully.!");
	
	
	}


}
