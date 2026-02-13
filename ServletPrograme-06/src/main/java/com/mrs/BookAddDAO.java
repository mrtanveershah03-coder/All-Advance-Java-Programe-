package com.mrs;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookAddDAO {
	
	public int insertBookData(BookBean bb) {
		
		int k = 0;
		
		try {
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO BOOK (bCode, bName, bPrice, bAuthor) VALUES (?, ?, ?, ?)");
			
			ps.setInt(1, bb.getbCode());
			ps.setString(2, bb.getbName());
			ps.setInt(3, bb.getbPrice());
			ps.setString(4, bb.getbAuthor());
			
			k = ps.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
