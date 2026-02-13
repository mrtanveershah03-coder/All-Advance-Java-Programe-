package com.mrs.login;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection con = null;
	
	public static Connection getConnection() {
		
		try {
			 Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","C##TANVEER_DB","1234");
			System.out.println("Class loaded");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
}
