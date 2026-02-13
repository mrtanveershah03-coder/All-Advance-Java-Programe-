package com.mrs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {
	String UerFirstName = null;
	public String ChekUerPresent(UsersModel um) {
		
		try {
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM USERDETAILS WHERE USERNAME = ? AND PASSWORD = ?");
			ps.setString(1, um.getUSERNAME());
			ps.setInt(2, um.getPASSWORD());
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				UerFirstName = rs.getString(3);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return UerFirstName;
		
	}
	
}
