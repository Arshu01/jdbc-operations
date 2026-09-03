package com.tap.model;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Stu1AndCouManytoManyLaunch {
	public static void main(String[] args) {
		
		Configuration conf=new Configuration();
		conf.configure();	
		conf.addAnnotatedClass(Student1.class);
		conf.addAnnotatedClass(Course.class);
		
		SessionFactory factory=conf.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		
		Student1 arshad=new Student1("Arshad");
		Student1 valli=new Student1("Valli");
		
		Course java=new Course("Java");
		Course phyton=new Course("Phyton");
		Course sql=new Course("Sql");
		
		ArrayList<Course> course =new ArrayList<Course>();
		course.add(java);
		course.add(phyton);
		course.add(sql);
		
		arshad.setCourses(course);
		
		ArrayList<Course> course1 =new ArrayList<Course>();
		course1.add(java);
		course1.add(sql);
		
		valli.setCourses(course1);
		
		
		session.persist(arshad);
		session.persist(valli);
		
		
		tx.commit();
	}
}
