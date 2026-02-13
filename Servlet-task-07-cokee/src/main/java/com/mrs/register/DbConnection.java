package com.mrs.register;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
public static Connection con = null;
	
	private DbConnection() {
		
	}
	
	public static Connection getCon() {
	    try {
	        Class.forName("oracle.jdbc.driver.OracleDriver");
	        con = DriverManager.getConnection(
	                "jdbc:oracle:thin:@localhost:1521:orcl",
	                "C##TANVEER_DB",
	                "1234");
	       
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return con;
	}
}
