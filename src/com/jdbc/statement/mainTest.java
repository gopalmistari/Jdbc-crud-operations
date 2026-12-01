package com.jdbc.statement;
import java.util.Scanner;

public class mainTest {
	
	public static void function() {
		System.out.println("Enter you'r choice: ");
		System.out.println("1. Insert record");
		System.out.println("2. Update record");
		System.out.println("3. Delete record");
		System.out.println("4. fetch record");
		Scanner sc=new Scanner(System.in);
		int choice=sc.nextInt();
		
		
		InsertData insert=new InsertData();
		UpdateData update=new UpdateData();
		DeleteData delete=new DeleteData();
		FetchData fetch=new FetchData();
		
		if(choice==1) {
			insert.insert();
			function();
			
		}
		else if(choice==2) {
			update.update();
			function();
		}
		else if(choice==3) {
			delete.delete();
			function();
			
		}
		else if(choice==4) {
			fetch.fetch();
			function();
		
		}
		else {
			System.out.println("Invalid choice..!");
			
		    function();
		}
	}
	public static void main(String args[]) {
		function();
		
	}


}
