package com.tap;

public class CargoPlane implements Plane{
	
	private String name;
	private int range;
	private Engine engine;
	

	public CargoPlane() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public CargoPlane(String name, int range) {
		super();
		this.name = name;
		this.range = range;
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
