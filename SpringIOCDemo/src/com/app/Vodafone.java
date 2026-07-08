package com.app;

public class Vodafone implements Sim {

	@Override
	public void calling() {
		System.out.println("Calling method from Vodafone");
	}

	@Override
	public void data() {
		System.out.println("Data method from Vodafone");

	}

}
