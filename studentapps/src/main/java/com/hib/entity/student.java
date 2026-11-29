package com.hib.entity;

import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class student 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "sid")
	private int sid;
	@Column(name ="sname")
	private String sname;
	@Column(name = "email")
	private String email;
	@Column(name = "address")
	private String address;
	@Column(name = "pincode")
	private int pincode;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="sdid")
	private studentdetails studentdetails;
	
	@OneToMany(mappedBy = "student1",cascade = CascadeType.ALL)
	private List<subject> subjects;
	
	
	
	
	public List<subject> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<subject> subjects) {
		this.subjects = subjects;
	}
	public studentdetails getStudentdetails() {
		return studentdetails;
	}
	public void setStudentdetails(studentdetails studentdetails) {
		this.studentdetails = studentdetails;
	}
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public student(int sid, String sname, String email, String address, int pincode) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.email = email;
		this.address = address;
		this.pincode = pincode;
	}
	public student(String sname, String email, String address, int pincode) {
		super();
		this.sname = sname;
		this.email = email;
		this.address = address;
		this.pincode = pincode;
	}
	public student() {
		super();
	}
	@Override
	public String toString() {
		return "student [sid=" + sid + ", sname=" + sname + ", email=" + email + ", address=" + address + ", pincode="
				+ pincode + ", studentdetails=" + studentdetails + "]";
	}
	
	
}
