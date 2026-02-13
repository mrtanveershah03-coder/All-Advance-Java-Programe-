package com.mrs.edit;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.mrs.DbCoonection;

public class BookUpdateDAO {
	
	public int UpdateData(ModelBookBean mbb) {
		int k =0;
		try {
			Connection con = DbCoonection.getCon();
			PreparedStatement ps = con.prepareStatement("UPDATE BOOK SET BPRICE = ? WHERE BCODE = ?");
			ps.setInt(1, mbb.getV1());
			ps.setInt(2, mbb.getV2());
			
			k = ps.executeUpdate();
			
		} catch (Exception e) {
			
		}
		return k;
	}
}
