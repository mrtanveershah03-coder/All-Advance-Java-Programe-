package com.mrs.register;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegDAO {
	
	public int getRagister(JavaBean jb) {
		
		int k = 0;
		
		try {
			
			Connection con = DbConnection.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO USER_DETAILS VALUES(?,?,?,?,?)");
			ps.setInt(1, jb.getId());
			ps.setString(2, jb.getfName());
			ps.setString(3, jb.getlName());
			ps.setString(4, jb.getMailId());
			ps.setInt(5, jb.getPass());
			k = ps.executeUpdate();
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return k;
	}
}
