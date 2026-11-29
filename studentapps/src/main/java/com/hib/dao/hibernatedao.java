package com.hib.dao;

import java.util.ArrayList;

import com.hib.entity.student;
import com.hib.entity.studentdetails;

public interface hibernatedao
{
	void insertstudent(student s);
	ArrayList<student> fetchall();
	student fetchone(int id);
	void delete(int id);
	void updatestudent(int id , String email ,String city);
}
