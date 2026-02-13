package com.mrs.retrive;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RetriveDAO {
	public MODEL model=null;
	
	public MODEL getBookInfor(int id) {
		
		try {
			
			Connection con = DbConnection.getCon();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM BOOK WHERE BCODE = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				model = new MODEL();
				model.setbCode(rs.getInt(1));
				model.setbName(rs.getString(2));
				model.setbPrice(rs.getInt(3));
				model.setbAuthor(rs.getString(4));
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		return model;
	}
}
