package com.mrs;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProductDAO {
	
//	private 	static final String dataInsertQuery = "INSERT INTO PRODUCT VALUES(?,?,?,?)";
	
	public int InsertData(ProductBean pb) {
		
		int k = 0;
		
		try {
			
			Connection con = DbConnection.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO PRODUCT VALUES(?,?,?,?)");
			
			ps.setInt(1, pb.getId());
			ps.setString(2, pb.getName());
			ps.setInt(3,pb.getQty());
			ps.setInt(4, pb.getPrice());
			
			k = ps.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
