package com.tap;

public class PassengerPlane implements Plane{

	private String name;
	private int range;
	private Engine engine;
	
	public PassengerPlane() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PassengerPlane(String name, int range, Engine engine) {
		super();
		this.name = name;
		this.range = range;
		this.engine = engine;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRange() {
		return range;
	}

	public void setRange(int range) {
		this.range = range;
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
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
		return "PassengerPlane [name=" + name + ", range=" + range + ", engine=" + engine + "]";
	}
	
}
