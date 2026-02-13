package com.mrs.login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mrs.reg.RegisterBean;

public class LoginDAO {
	
	public int getRegisterBean(RegisterBean rb) {
		int k = 0;
		try {
			
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("Select * from UserReg45 where UNAME = ? AND PWORD = ?");
			ps.setString(1, rb.getUname());
			ps.setString(2, rb.getPword());
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				k = 1;
			}		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return k;
		
	}
}
