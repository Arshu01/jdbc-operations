package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchAndDelete {
	public static void main(String[] args) {
		Configuration con =new Configuration();
		con.configure();
		con.addAnnotatedClass(Student.class);
		SessionFactory factory =con.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tran=session.beginTransaction();
		Student s=session.get(Student.class,2);
		session.delete(s);
		tran.commit();
	}
}
