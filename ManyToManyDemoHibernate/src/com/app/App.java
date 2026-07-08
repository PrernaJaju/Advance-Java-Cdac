package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.app.entity.Course;
import com.app.entity.Student;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//1. Get Session Factory
		
		SessionFactory factory = 
				new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Student.class)
				.addAnnotatedClass(Course.class)
				.buildSessionFactory();
		
		//2. Get Session
		Session session = factory.openSession();
		
		//3.Begin a Transaction
		
		session.beginTransaction();
		
		
//		Student s = new Student("Prerna" ,"Jaju","prerna@gmail.com");
//		session.persist(s);
//	
//		Course c1 = new Course("Maths");
//		Course c2 = new Course("Science");
//
//		c1.add(s);
//		c2.add(s);
//		System.out.println("saving courses");
//		session.persist(c1);
//		session.persist(c2);
		
		Course c1 = new Course("OOP");
		Student s = new Student("Yash" ,"Jaju","yash@gmail.com");
		session.persist(c1);
		session.persist(s);
		c1.add(s);

		System.out.println("saving courses");

		session.getTransaction().commit();
		
		// 5. Close session
		
		session.close();
		
		//6. FCATORY CLOSE
		factory.close();
		
	}
}
