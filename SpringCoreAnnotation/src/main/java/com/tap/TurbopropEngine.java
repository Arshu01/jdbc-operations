package com.tap;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class TurbopropEngine extends Engine {
	
	

	@Override
	public String toString() {
		return "TurbopropEngine [getCompanyName()=" + getCompanyName() + "]";
	}

	
	
}
