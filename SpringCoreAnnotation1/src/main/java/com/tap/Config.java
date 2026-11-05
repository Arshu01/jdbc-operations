package com.tap;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.tap")
public class Config {
	
	@Bean
	@Primary
    public TurbopropEngine getTpe() {
		
		TurbopropEngine te=new TurbopropEngine();
		
		te.setCompanyName("Qatar");
		return te;
	}
	@Bean
	public CargoPlane getCargoPlane() {
		CargoPlane cp= new CargoPlane();
		cp.setName("c-200");
		cp.setRange(2000);
		cp.setEngine(getTpe());
		return cp;
	}
}
