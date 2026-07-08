package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mobile {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		/*
		Vodafone v = new Vodafone();
		v.calling();
		v.data();
		
		Jio j = new Jio();
		j.calling();
		j.data();
		
		Sim s = new Jio();
		s.calling();
		s.data();
		*/
		/*
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Vodafone v = (Vodafone) context.getBean("Vodafone");
		v.calling();
		v.data();
		
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Jio j = (Jio) context.getBean("Jio");
		j.calling();
		j.data();
*/
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Sim s = (Sim) context.getBean("Sim");
		s.calling();
		s.data();
	
	}
}
