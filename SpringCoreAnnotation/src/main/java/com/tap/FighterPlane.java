package com.tap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FighterPlane implements Plane{
	private String name;
	private int range;
	
	@Autowired
	@Qualifier("turbojetEngine")
	private Engine engine;
	
	public FighterPlane() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public FighterPlane(String name, int range, Engine engine) {
		super();
		this.name = name;
		this.range = range;
		this.engine = engine;
	}



	@Override
	public void takeoff() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void fly() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void land() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public String toString() {
		return "FighterPlane [name=" + name + ", range=" + range + ", engine=" + engine + "]";
	}
	
	
}
