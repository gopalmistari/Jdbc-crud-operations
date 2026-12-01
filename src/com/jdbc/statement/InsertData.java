package com.jdbc.statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertData {
	
	public  void getInsertRecord(String firstname,String lastname,String city,String email,int salary) {
		
		Connection connection=null;
		PreparedStatement ps=null;
		try {
			connection=	GeneralConnection.getConnection();
		
		 ps=connection.prepareStatement("insert into atm(firstname,lastname,city,email,salary)values(?,?,?,?,?)");
		ps.setString(1, firstname);
		ps.setString(2, lastname);
		ps.setString(3, city);
		ps.setString(4, email);
		ps.setInt(5, salary);
		ps.execute();
		connection.close();
		ps.close();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
	}
	public  void insert() {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter employee firstname: ");
		String firstname=sc.next();
		System.out.println("Enter employee lastname: ");
		String lastname=sc.next();
		System.out.println("Enter employee city: ");
		String city=sc.next();
		System.out.println("Enter employee  email: ");
		String email=sc.next();
		System.out.println("Enter employee salary: ");
		int salary=sc.nextInt();
		
		getInsertRecord(firstname,lastname,city,email,salary);
		
		
		System.out.println("R successfully");
		
	}
	
}
