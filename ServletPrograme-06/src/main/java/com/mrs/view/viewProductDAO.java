package com.mrs.view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mrs.BookBean;
import com.mrs.DbCoonection;

public class viewProductDAO {
	
	public List<BookBean> getBookList() {
		
		List<BookBean> bookslist = new ArrayList<BookBean>();
		
		try {
			
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM BOOK");
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				BookBean bb = new BookBean();
				bb.setbCode(rs.getInt(1));
				bb.setbName(rs.getString(2));
				bb.setbPrice(rs.getInt(3));
				bb.setbAuthor(rs.getString(4));
				bookslist.add(bb);
			}
			
			
			
		} catch (Exception e) {
			
		}
		
		return bookslist;
	}
}
