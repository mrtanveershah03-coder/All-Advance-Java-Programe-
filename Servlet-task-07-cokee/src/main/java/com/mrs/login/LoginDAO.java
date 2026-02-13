package com.mrs.login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mrs.register.DbConnection;
import com.mrs.register.JavaBean;

import jakarta.servlet.http.HttpServletRequest;

public class LoginDAO {
	public JavaBean jb = null;
	
	public JavaBean getJavaBean(HttpServletRequest req) {
		
		try {
			
			Connection con = DbConnection.getCon();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM USER_DETAILS WHERE ID = ? AND PASS = ?");
			ps.setInt(1, Integer.parseInt(req.getParameter("id")));
			ps.setInt(2, Integer.parseInt(req.getParameter("pass")));
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				
				jb = new JavaBean();
				jb.setId(rs.getInt(1));
				jb.setfName(rs.getString(2));
				jb.setlName(rs.getString(3));
				jb.setMailId(rs.getString(4));
				jb.setPass(rs.getInt(5));
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return jb;
	}
	
	
}
