package com.oops;

public class Child {
	private  int studentId;
	private String studentName;
	private long MobileNo;
	private String EmailId;
	
	public void setstudentId(int studentId) {
		this.studentId=studentId;
		
	}
	int getstudentId(){
		return studentId;
		
	}
	public void setstudentName(String studentName) {
		this.studentName=studentName;
		
	}
	String getstudentName() {
		return studentName;
	}
	public void setMobileNo(long MobileNo) {
		this.MobileNo=MobileNo;
		
	}
	long getMobileNo() {
		return MobileNo; 
	}
	public void setEmailId(String EmailId) {
		this .EmailId=EmailId;
		
	}
	String getEmailId() {
		return EmailId;
	}

	

}
