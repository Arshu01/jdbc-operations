package com.tap;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sid;
	private String sname;
	private int sage;
	private String semail;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getSage() {
		return sage;
	}
	public void setSage(int sage) {
		this.sage = sage;
	}
	public String getSemail() {
		return semail;
	}
	public void setSemail(String semail) {
		this.semail = semail;
	}
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Student(String sname, int sage, String semail) {
	    this.sname = sname;
	    this.sage = sage;
	    this.semail = semail;
	}
	
	public Student(int sid, String sname, int sage, String semail) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.sage = sage;
		this.semail = semail;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sage=" + sage + ", semail=" + semail + "]";
	}
}
