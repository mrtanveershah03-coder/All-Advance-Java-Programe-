package com.mrs.retrive;

public class MODEL {
	
	 private int bCode;                                     
	 private String bName;                                             
	 private int bPrice;                                             
	 private String bAuthor;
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
	 @Override
	 public String toString() {
		return "MODEL [bCode=" + bCode + ", bName=" + bName + ", bPrice=" + bPrice + ", bAuthor=" + bAuthor + "]";
	 }
	 
	 
}
