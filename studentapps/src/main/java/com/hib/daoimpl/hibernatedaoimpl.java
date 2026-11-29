package com.hib.daoimpl;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.hib.dao.hibernatedao;
import com.hib.entity.student;
import com.hib.entity.studentdetails;
import com.hib.entity.subject;

public class hibernatedaoimpl implements hibernatedao
{
	Session session;
	private Transaction t;
	public hibernatedaoimpl()
	{
		session=new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(student.class)
				.addAnnotatedClass(studentdetails.class)
				.addAnnotatedClass(subject.class)
				.buildSessionFactory()
				.openSession();
	}
	@Override
	public void insertstudent(student sd) 
	{
		t = session.beginTransaction();
		session.save(sd);
		t.commit();
		System.out.println("insert completed");
	}
	@Override
	public ArrayList<student> fetchall()
	{
		Query q = session.createQuery("from student");
		ArrayList<student> s1 = (ArrayList<student>) q.list();
		return s1;
	}
	@Override
	public student fetchone(int id) 
	{
		student s = session.get(student.class, id);
		return s;
	}
	@Override
	public void delete(int id) 
	{
		student s = fetchone(id);
		if(s == null)
		{
			System.out.println("student data is not there ra pulka");
		}
		else
		{
			t = session.beginTransaction();
			session.delete(s);
			t.commit();
			System.out.println("you are deleted sucessfully");
		}
		
	}
	@Override
	public void updatestudent(int id, String email,String city) 
	{
		student s = session.get(student.class, id);
		if (s!=null)
		{
			s.setEmail(email);
			s.getStudentdetails().setCity(city);
			t= session.beginTransaction();
			session.persist(s);
			t.commit();
		}
		else
		{
			System.out.println("student object is not there ra pulka");
		}
	}
	
}
