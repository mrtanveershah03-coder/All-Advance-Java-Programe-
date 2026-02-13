package com.mrs.login;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbCoonection {
	
	public static Connection con = null;
	
	private DbCoonection() {
		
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
