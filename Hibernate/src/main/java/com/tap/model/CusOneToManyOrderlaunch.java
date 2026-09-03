package com.tap.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CusOneToManyOrderlaunch {
	
	public static void main(String[] args) {
		Configuration conf=new Configuration();
		conf.configure();	
		conf.addAnnotatedClass(Orders.class);
		conf.addAnnotatedClass(Customer.class);
		conf.addAnnotatedClass(CustomerDetails.class);
		
		SessionFactory factory=conf.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		
		//using Different at a time 
		
//		Orders noodles=new Orders("Noodles",150);
//		Orders gobi=new Orders("gobi",120);
//		Orders rice=new Orders("rice",80);
//		
//		Customer c=session.get(Customer.class, 1);
//		
//		noodles.setCustomer(c);
//		gobi.setCustomer(c);
//		rice.setCustomer(c);
//		
//		session.save(noodles);
//		session.save(gobi);
//		session.save(rice);
		
		
		//Getting all details of one customer multiple orders
		
//		Customer c=session.get(Customer.class,1);
//		List<Orders> orders=c.getOrders();
//		for(Orders orders1:orders) {
//			System.out.println(orders1);
//		}
		
		
		//Using all at a time 
		
		Customer c=new Customer("Sai");
		
		CustomerDetails cd=new CustomerDetails("Btm","Sai@gmail.com","9356875516");
		c.setCustomerDetails(cd);
		
		//Here we are taking the orders
		Orders ChillyChiken=new Orders("ChillyChiken",220);
		Orders DragonChiken=new Orders("DragonChiken",200);
		
		//here adding group of orders
		ArrayList<Orders> orders=new ArrayList<Orders>();
		orders.add(ChillyChiken);
		orders.add(DragonChiken);
		
		c.setOrders(orders);
		
		//here adding customer id
		ChillyChiken.setCustomer(c);
		DragonChiken.setCustomer(c);
		session.persist(c);
		
		//if we want to delete one orderitem whole would be deleted so we delete one means we change cascade remove delete and add allit will take only one delete in orders
		
		
		tx.commit();
	}
}
