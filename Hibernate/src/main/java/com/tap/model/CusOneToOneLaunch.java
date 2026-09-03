//Here we are taking customer and customerOrders
package com.tap.model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CusOneToOneLaunch {
	public static void main(String[] args) {
		
		Configuration conf=new Configuration();
		conf.configure();	
		conf.addAnnotatedClass(Customer.class);
		conf.addAnnotatedClass(CustomerDetails.class);
		
		SessionFactory factory=conf.buildSessionFactory();
		Session session = factory.openSession();
		
		Transaction tx= session.beginTransaction();
		
		//1)save
//		Customer c =new Customer("Valli");
//		CustomerDetails cd=new CustomerDetails("Btm2","9440883174","Valli@gmail.com");
//		c.setCustomerDetails(cd);
//		session.persist(c);            //persist kato save
		
		
		//2)get
//		Customer s=session.get(Customer.class,1);
//		System.out.println(s);
		
		//3)Delete
//		Customer s=session.get(Customer.class,2);
//		session.remove(s);      //delete is known as remove
		//if we use persist in cascade only delete in customer not in customerdetails
		
		//4)Update
//		CustomerDetails s=session.get(CustomerDetails.class,2);
//		s.setPhoneNumber("7382183174");
		
		
		//By Directional Lanuch 
		
		//1)get
		CustomerDetails cd=session.get(CustomerDetails.class,1);
		System.out.println(cd);
		tx.commit();
	}

}
