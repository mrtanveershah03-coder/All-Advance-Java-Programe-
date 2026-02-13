package com.mrs.reg;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RegisterBean implements Serializable{
	  
	 private String uname;
	 private String pword;
	 private String fname;
	 private String addr;
	 private String lname;
	 private String mid;
	 private String phno;
	 
	 
	 public RegisterBean() {}


	 public String getUname() {
		 return uname;
	 }


	 public void setUname(String uname) {
		 this.uname = uname;
	 }


	 public String getPword() {
		 return pword;
	 }


	 public void setPword(String pword) {
		 this.pword = pword;
	 }


	 public String getFname() {
		 return fname;
	 }


	 public void setFname(String fname) {
		 this.fname = fname;
	 }


	 public String getAddr() {
		 return addr;
	 }


	 public void setAddr(String addr) {
		 this.addr = addr;
	 }


	 public String getLname() {
		 return lname;
	 }


	 public void setLname(String lname) {
		 this.lname = lname;
	 }


	 public String getMid() {
		 return mid;
	 }


	 public void setMid(String mid) {
		 this.mid = mid;
	 }


	 public String getPhno() {
		 return phno;
	 }


	 public void setPhno(String phno) {
		 this.phno = phno;
	 }


	 @Override
	 public String toString() {
		return "RegisterBean [uname=" + uname + ", pword=" + pword + ", fname=" + fname + ", addr=" + addr + ", lname="
				+ lname + ", mid=" + mid + ", phno=" + phno + "]";
	 }
	 
	 
	
}
