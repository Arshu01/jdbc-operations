package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchAndUpdate {
	public static void main(String[] args) {
		Configuration con =new Configuration();
		con.configure();
		con.addAnnotatedClass(Student.class);
		SessionFactory factory =con.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tran=session.beginTransaction();
		Student s=session.get(Student.class,1); 
		s.setSage(30);
		s.setSemail("Arshad2363@gmail.com");
		session.update(s);
		Student s1=session.get(Student.class,1); 
		System.out.println(s1);
		tran.commit();
	}
}
