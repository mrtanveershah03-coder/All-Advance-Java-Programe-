package com.mrs.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	
	public static Connection con = null;
	
	public static Connection getCon(){
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","C##TANVEER_DB","1234");
			System.out.println("successfully..........");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
	
}
