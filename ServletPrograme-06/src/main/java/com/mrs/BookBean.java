package com.mrs;

import java.io.Serializable;

public class BookBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private int bCode;
	private String bName;
	private int bPrice;
	private String bAuthor;
	private String met;
	
	
	public String getMet() {
		return met;
	}
	public void setMet(String met) {
		this.met = met;
	}
	public BookBean() {
		super();
	}
	public int getbCode() {
		return bCode;
	}
	public void setbCode(int bCode) {
		this.bCode = bCode;
	}
	public String getbName() {
		return bName;
	}
	public void setbName(String bName) {
		this.bName = bName;
	}
	public int getbPrice() {
		return bPrice;
	}
	public void setbPrice(int bPrice) {
		this.bPrice = bPrice;
	}
	public String getbAuthor() {
		return bAuthor;
	}
	public void setbAuthor(String bAuthor) {
		this.bAuthor = bAuthor;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	@Override
	public String toString() {
		return "BookBean [bCode=" + bCode + ", bName=" + bName + ", bPrice=" + bPrice + ", bAuthor=" + bAuthor + "]";
	}
	
	
	
}
