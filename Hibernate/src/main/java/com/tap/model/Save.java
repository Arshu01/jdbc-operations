package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Save {
	public static void main(String[] args) {
		
		Configuration conf=new Configuration();
		conf.configure();	
		conf.addAnnotatedClass(Student.class);
		SessionFactory factory=conf.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		Student std=new Student("Valli",21,"Valli@gmail.com");
		session.save(std);
		tx.commit();
	}
}
