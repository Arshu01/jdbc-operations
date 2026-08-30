package com.tap.model;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.Query;

public class FetchAllDataUsingHQL {
	public static void main(String[] args) {
		Configuration con =new Configuration();
		con.configure();
		con.addAnnotatedClass(Student.class);
		SessionFactory factory =con.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tran=session.beginTransaction();
		
		String hql="FROM Student s";
		Query q=session.createQuery(hql);
		List<Student> list=q.getResultList();
		for(Student student:list) {
			System.out.println(student);
		}
		tran.commit();
	}
}
