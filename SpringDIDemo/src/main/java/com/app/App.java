package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		
		@SuppressWarnings("resource")
		ApplicationContext con = new ClassPathXmlApplicationContext("beans.xml");
		Human human = con.getBean("human",Human.class);
		human.pump();
	}

}
