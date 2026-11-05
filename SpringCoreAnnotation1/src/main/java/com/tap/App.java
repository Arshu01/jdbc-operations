package com.tap;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
//		ApplicationContext context =new ClassPathXmlApplicationContext("applicationContext.xml");
		 ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		System.out.println(context);
		
		
//		CargoPlane plane=context.getBean(CargoPlane.class);
//		System.out.println(plane);
//		System.out.println(plane);
		
//    // Using setname and setrange to set the values  cargo plane 1
//		CargoPlane plane=context.getBean(CargoPlane.class);
//		plane.setName("C-130");
//		plane.setRange(10000);
//		System.out.println(plane);
		
		
//	 //Using setname and setrange using DI-Injection cargo plane 2
//		CargoPlane plane=(CargoPlane) context.getBean("cp");
//		System.out.println(plane);	
		
		
////		 //Using constructors using DI-Injection cargo plane 3
//			CargoPlane cargoPlane=(CargoPlane) context.getBean("cp");
//			System.out.println(cargoPlane);	
//			
//			PassengerPlane passengerPlane=(PassengerPlane) context.getBean("pp");
//			System.out.println(passengerPlane);
		
		
		//Here iam using the Annotations 
		
		CargoPlane plane=(CargoPlane)context.getBean("getCargoPlane");
		System.out.println(plane);
		
		//Automatic oo reference create karlatha jvm small letters fighterPlane 
		FighterPlane fp=(FighterPlane)context.getBean("fighterPlane");
		System.out.println(fp);
		
	}
}
