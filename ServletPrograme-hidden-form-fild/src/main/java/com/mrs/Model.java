package com.mrs;

public class Model {
	
	private int BCODE;
	private String BNAME;
	private int BPRICE;
	private String BAUTHOR;
	
	public int getBCODE() {
		return BCODE;
	}
	public void setBCODE(int bCODE) {
		BCODE = bCODE;
	}
	public String getBNAME() {
		return BNAME;
	}
	public void setBNAME(String bNAME) {
		BNAME = bNAME;
	}
	public int getBPRICE() {
		return BPRICE;
	}
	public void setBPRICE(int bPRICE) {
		BPRICE = bPRICE;
	}
	public String getBAUTHOR() {
		return BAUTHOR;
	}
	public void setBAUTHOR(String bAUTHOR) {
		BAUTHOR = bAUTHOR;
	}
	@Override
	public String toString() {
		return "Model [BCODE=" + BCODE + ", BNAME=" + BNAME + ", BPRICE=" + BPRICE + ", BAUTHOR=" + BAUTHOR + "]";
	}
	
	
	
	
}

//
//BCODE BNAME          BPRICE BAUTHOR
//---------- ---------- ---------- ----------
//    1 java               30 james
//    2 python            300 tanveer
