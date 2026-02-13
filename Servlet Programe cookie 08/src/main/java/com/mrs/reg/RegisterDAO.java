package com.mrs.reg;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.mrs.login.DbCoonection;

public class RegisterDAO {
	
	public int inserRaisterData(RegisterBean rb) {
		
		int k = 0;
		
		try {
			
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO UserReg45 VALUES(?,?,?,?,?,?,?)");
			ps.setString(1, rb.getUname());
			ps.setString(2, rb.getPword());
			ps.setString(3, rb.getFname());
			ps.setString(4, rb.getLname());
			ps.setString(5, rb.getAddr());
			ps.setString(6, rb.getMid());
			ps.setString(7, rb.getPhno());
			k = ps.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return k;
		
	}
}
