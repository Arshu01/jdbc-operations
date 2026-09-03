package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateUsingUpdate {
	public static void main(String[] args) {
		Configuration conf=new Configuration();
		conf.configure();
		conf.addAnnotatedClass(Student.class);
		
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		
		Transaction tran=ses.beginTransaction();
		
		Student s=new Student();
		
		// Update method  1
//		    s.setSid(1); // Which row? They selected the row
//		    s.setSage(25);
//			s.setSemail("Arshad9440@gmail.com");
//			ses.update(s);
			
			
			// saveOrUpdate   2
			 
    s.setSid(5);// if id is not in db, it cause OptimisticLockException.
			
	// if we want to add this id , need to change statergy (employee.hbm.xml ) <generator class="assigned"/>
    // if we didn't change statergy it will act like update().
			s.setSemail("Arshad9440@gmail.com");
       		ses.saveOrUpdate(s);// need to change statergy (employee.hbm.xml ) <generator class="assigned"/>
				
			tran.commit();//change permanent change in db
	}
}
