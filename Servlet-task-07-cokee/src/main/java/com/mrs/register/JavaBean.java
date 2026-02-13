package com.mrs.register;

import java.io.Serializable;

public class JavaBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private int id;
	private String fName;
	private String lName;
	private String mailId;
	private int pass;
	
	public JavaBean() {}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public int getPass() {
		return pass;
	}

	public void setPass(int pass) {
		this.pass = pass;
	}	
	
}
