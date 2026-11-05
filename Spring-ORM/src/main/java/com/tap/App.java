package com.tap;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tap.Student;

public class App {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("applicationContext.xml");
		SessionFactory factory=context.getBean(SessionFactory.class);
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		Student std=new Student("Arshad",21,"Arshad@gmail.com");
		session.save(std);
		tx.commit();
	}
	
}
