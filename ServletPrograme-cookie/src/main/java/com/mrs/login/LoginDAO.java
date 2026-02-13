package com.mrs.login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.http.HttpServletRequest;

public class LoginDAO {
	
	Model mod = null;
	
	
	public Model chekModel(HttpServletRequest req) {
		int id = Integer.parseInt(req.getParameter("uName"));
		int pass = Integer.parseInt(req.getParameter("psw"));
		
		try {
//			System.out.println(id);//
//			System.out.println(pass);//
			
			
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM USER_DETAILS WHERE ID = ? AND PASS = ?");
			ps.setInt(1, id);
			ps.setInt(2, pass);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				mod = new Model();
				mod.setId(rs.getInt(1));
				mod.setfName(rs.getString(2));
				mod.setlName(rs.getString(3));
				mod.setMail(rs.getString(4));
				mod.setPass(rs.getInt(5));
				
				System.out.println(mod);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mod;
	}
}
