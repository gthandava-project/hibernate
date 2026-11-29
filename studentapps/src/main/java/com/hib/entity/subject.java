package com.hib.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "subject")
public class subject 
{
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Id
	@Column(name="subid")
	private int subid;
	@Column(name="subname")
	private String subname;
	@Column(name="noofhrs")
	private int noofhrs;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="sid")
	private student student1;
	
	
	
	public student getStudent1() {
		return student1;
	}
	public void setStudent1(student student1) {
		this.student1 = student1;
	}
	public int getSubid() {
		return subid;
	}
	public void setSubid(int subid) {
		this.subid = subid;
	}
	public String getSubname() {
		return subname;
	}
	public void setSubname(String subname) {
		this.subname = subname;
	}
	public int getNoofhrs() {
		return noofhrs;
	}
	public void setNoofhrs(int noofhrs) {
		this.noofhrs = noofhrs;
	}
	public subject(int subid, String subname, int noofhrs) {
		super();
		this.subid = subid;
		this.subname = subname;
		this.noofhrs = noofhrs;
	}
	public subject(String subname, int noofhrs) {
		super();
		this.subname = subname;
		this.noofhrs = noofhrs;
	}
	public subject() {
		super();
	}
	@Override
	public String toString() {
		return "subject [subid=" + subid + ", subname=" + subname + ", noofhrs=" + noofhrs + "]";
	}
	
	
}
