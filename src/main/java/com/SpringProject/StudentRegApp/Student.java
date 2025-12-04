package com.SpringProject.StudentRegApp;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "student")
public class Student {
	
	@Id
	private String id;
	private String studentName;
	private String studentAdd;
	private String phoneNo;
	public Student(String id, String studentName, String studentAdd, String phoneNo) {
		super();
		this.id = id;
		this.studentName = studentName;
		this.studentAdd = studentAdd;
		this.phoneNo = phoneNo;
	}
	public Student() {}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getStudentAdd() {
		return studentAdd;
	}
	public void setStudentAdd(String studentAdd) {
		this.studentAdd = studentAdd;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", studentName=" + studentName + ", studentAdd=" + studentAdd + ", phoneNo="
				+ phoneNo + "]";
	}
	
		
}
