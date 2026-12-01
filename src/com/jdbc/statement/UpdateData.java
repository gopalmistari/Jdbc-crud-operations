package com.jdbc.statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateData {
	public  void getUpdateRecord(String lastname, String city,int id) {
		try {
			Connection connection=GeneralConnection.getConnection();
			
			PreparedStatement ps=connection.prepareStatement("update employees set lastname=? ,city=?where id=?");
			ps.setString(1, lastname);	
			ps.setString(2, city);
			ps.setInt(3, id);
			ps.executeLargeUpdate();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		System.out.println("record updated successfully");
		
	}
	public  void update() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee lastname: ");
		String lastname=sc.next();
		System.out.println("Enter employee city: ");
		String city=sc.next();
		System.out.println("Enter employee id: ");
		int id=sc.nextInt();
		
		
		getUpdateRecord(lastname,city,id);
		
		
		
	}
}


