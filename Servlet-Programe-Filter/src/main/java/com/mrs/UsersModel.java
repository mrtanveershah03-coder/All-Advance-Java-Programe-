package com.mrs;

public class UsersModel {
	
	private String USERNAME;
	private int PASSWORD;
	private String UFNAME;
	private String ULNAME;
	private String MAILID;
	private int PHNUMBER;
	public String getUSERNAME() {
		return USERNAME;
	}
	public void setUSERNAME(String uSERNAME) {
		USERNAME = uSERNAME;
	}
	public int getPASSWORD() {
		return PASSWORD;
	}
	public void setPASSWORD(int pASSWORD) {
		PASSWORD = pASSWORD;
	}
	public String getUFNAME() {
		return UFNAME;
	}
	public void setUFNAME(String uFNAME) {
		UFNAME = uFNAME;
	}
	public String getULNAME() {
		return ULNAME;
	}
	public void setULNAME(String uLNAME) {
		ULNAME = uLNAME;
	}
	public String getMAILID() {
		return MAILID;
	}
	public void setMAILID(String mAILID) {
		MAILID = mAILID;
	}
	public int getPHNUMBER() {
		return PHNUMBER;
	}
	public void setPHNUMBER(int pHNUMBER) {
		PHNUMBER = pHNUMBER;
	}
	@Override
	public String toString() {
		return "EmployeeModel [USERNAME=" + USERNAME + ", PASSWORD=" + PASSWORD + ", UFNAME=" + UFNAME + ", ULNAME="
				+ ULNAME + ", MAILID=" + MAILID + ", PHNUMBER=" + PHNUMBER + "]";
	}
	
	
	
	
	
}
