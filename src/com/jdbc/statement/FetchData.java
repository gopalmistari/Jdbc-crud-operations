package com.jdbc.statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class FetchData {
	public static  void FetchRecord(int id) {
		try {
			Connection connection=GeneralConnection.getConnection();
			PreparedStatement ps=connection.prepareStatement("select*from employees where id=?");
			ps.setInt(1, id);
			
			ResultSet resultSet=ps.executeQuery();
			
			while(resultSet.next()) {
				System.out.println("id: "+resultSet.getInt(1));
				System.out.println("firstname: "+resultSet.getString(2));
				System.out.println("lastname: "+resultSet.getString(3));
				System.out.println("city: "+resultSet.getString(4));
				System.out.println("email: "+resultSet.getString(5));
				System.out.println("salary: "+resultSet.getString(6));
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	public  void fetch() {
		
		System.out.println("enter employee id: ");
		Scanner sc=new Scanner(System.in);
		int id = sc.nextInt();
		FetchRecord(id);
		
		System.out.println(" fetched all record successfully");
	}

}
