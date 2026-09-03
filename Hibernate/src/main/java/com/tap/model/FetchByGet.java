package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchByGet {
	public static void main(String[] args) {
		Configuration conf=new Configuration();
		conf.configure();
		conf.addAnnotatedClass(Student.class);
		SessionFactory factory=conf.buildSessionFactory();
		Session session= factory.openSession();
		Transaction tran= session.beginTransaction();
		Student s=session.get(Student.class,2);
		System.out.println(s);
		tran.commit();
	}
}
