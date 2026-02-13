package com.mrs.login;

public class Model {	
	
	 private int id;
	 private String fName;
	 private String lName;
	 private String mail;
	 private int pass;
	 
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
	 public String getMail() {
		 return mail;
	 }
	 public void setMail(String mail) {
		 this.mail = mail;
	 }
	 public int getPass() {
		 return pass;
	 }
	 public void setPass(int pass) {
		 this.pass = pass;
	 }
	 
	 @Override
	 public String toString() {
		return "Model [id=" + id + ", fName=" + fName + ", lName=" + lName + ", mail=" + mail + ", pass=" + pass + "]";
	 }
	 
	 
}
