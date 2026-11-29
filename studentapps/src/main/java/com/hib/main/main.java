package com.hib.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.hibernate.Transaction;

import com.hib.dao.hibernatedao;
import com.hib.daoimpl.hibernatedaoimpl;
import com.hib.entity.student;
import com.hib.entity.studentdetails;
import com.hib.entity.subject;

public class main 
{

	private static Transaction t;
	private static hibernatedao hiber;

	public static void main(String[] args) 
	{
//		student s1 = new student("reddy","greddy07@gmail.com","gannavaramqu",523224);
		hiber = new hibernatedaoimpl();
		
//		hiber.updatestudent(102, "gayamreddy@gmail.com", "guntur");
		

		subject sub= new subject("html",12);
		subject sub1= new subject("css",19);
		
		
		subject sub2= new subject("java",52);
		subject sub3= new subject("js",32);
		
		
		subject sub4 = new subject("magic",65);
		subject sub5 = new subject("science",53);
		
		List<subject> set1 = new ArrayList<subject>();
		set1.add(sub1);
		set1.add(sub1);
		
		
		List<subject> set2 = new ArrayList<subject>();
		set2.add(sub2);
		set2.add(sub3);
		
		List<subject> set3 = new ArrayList<subject>();
		set3.add(sub4);
		set3.add(sub5);
		
		studentdetails sd = new studentdetails("7855","bang","ka");
		student s = new student("virat","virat@gmail.com","bang",24432);
		s.setStudentdetails(sd);
		sd.setStudent(s);
		sub.setStudent1(s);
		sub1.setStudent1(s);
		s.setSubjects(set1);
		
		
        studentdetails sd1 = new studentdetails("75257","kang","mult");
		student s1 = new student("cr7","cr7@gmail.com","por",7575);
		s.setStudentdetails(sd1);
		sd.setStudent(s1);
		sub2.setStudent1(s1);
		sub3.setStudent1(s1);
		s1.setSubjects(set2);
		
		studentdetails sd2= new studentdetails("4645","mumbai","maharastra");
		student s2 = new student("dr doom","doom07@gmail.com","vatica",7845545);
		s2.setStudentdetails(sd2);
		sd2.setStudent(s2);
		s2.setSubjects(set3);
		sub4.setStudent1(s2);
		sub5.setStudent1(s2);
		
		
		
		
//		hiber.insertstudent(s);		
		hiber.insertstudent(s2);
		System.out.println("gotit");
		
//		ArrayList<student> s = hiber.fetchall();
//		for (student s1 : s)
//		{
//			System.out.println(s1);
//		}
		
		
		
//		studentdetails s2 = new studentdetails("72878","vijayawada","andhrapradesh");
//		s1.setStudentdetails(s2);
//		hiber.insertstudent(s1);
		
		
		
		
		
//		hiber.insertstudent(s1);
//		ArrayList<student>  stu= hiber.fetchall();
//		for(student s : stu)
//		{
//			System.out.println(s);
//		}
//		
//		System.out.println("you are 100 persent correct");
		
//		student s = hiber.fetchone(2);
//		System.out.println(s);
		
//		hiber.delete(52);
//		hiber.updatestudent(1, "kgthandava@gmail.com");
		
	}

}
