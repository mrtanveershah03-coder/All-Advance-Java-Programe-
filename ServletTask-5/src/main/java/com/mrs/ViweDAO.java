package com.mrs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ViweDAO {
	
	public List<ProductBean> ViewData(){
		
		List<ProductBean> productList = new ArrayList<ProductBean>();
		
		try {
			
			Connection con = DbConnection.getCon();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM PRODUCT");
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				ProductBean pb = new ProductBean();
				pb.setId(rs.getInt(1));
				pb.setName(rs.getString(2));
				pb.setPrice(rs.getInt(3));
				pb.setQty(rs.getInt(4));
				productList.add(pb);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return productList;
	}
}
