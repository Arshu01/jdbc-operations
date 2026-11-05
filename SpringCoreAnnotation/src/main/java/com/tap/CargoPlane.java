package com.tap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CargoPlane implements Plane{
	
//	@Value("CT -100")
	private String name;
//	@Value("2000")
	private int range;
	
	@Autowired
	private Engine engine;
	

	public CargoPlane() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
//	@Autowired
	public CargoPlane(
//			@Value("Ct-100") 
			String name,
//			@Value("4000")
			int range) {
		super();
		this.name = name;
		this.range = range;
	}



	public String getName() {
		return name;
	}

	@Autowired
	public void setName(
			@Value("Ct-100")
			String name) {
		this.name = name;
	}

	public int getRange() {
		return range;
	}
	
	@Autowired
	public void setRange(
			@Value("4000")
			int range) {
		this.range = range;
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


	public Engine getEngine() {
		return engine;
	}



	public void setEngine(Engine engine) {
		this.engine = engine;
	}



	@Override
	public String toString() {
		return "CargoPlane [name=" + name + ", range=" + range + ", engine=" + engine + "]";
	}

	
}
