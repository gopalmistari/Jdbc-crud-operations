package com.jdbc.statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteData {
	public static void getDeleteRecord(int id) {
		try {
			Connection connection=GeneralConnection.getConnection();
			

			PreparedStatement preparedStatement=connection.prepareStatement("delete from employees where id=?");
			preparedStatement.setInt(1, id);
			preparedStatement.execute();
			
	
		System.out.println("record deleted successfully");
		
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	public void delete() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee id: ");
		int id=sc.nextInt();
		getDeleteRecord(id);
	}

}
