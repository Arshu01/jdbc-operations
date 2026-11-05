package com.tap;

import org.springframework.stereotype.Component;

@Component
public class TurbojetEngine extends Engine{

	@Override
	public String toString() {
		return "TurbojetEngine [getCompanyName()=" + getCompanyName() + "]";
	}

}
