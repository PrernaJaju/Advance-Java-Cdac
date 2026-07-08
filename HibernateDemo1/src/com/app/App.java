package com.app;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.entity.Instructor;
import com.app.entity.InstructorDeatils;

public class App {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			//1. Get Session Factory
			
			SessionFactory factory = 
					new Configuration()
					.configure("hibernate.cfg.xml")
					.addAnnotatedClass(Instructor.class)
					.addAnnotatedClass(InstructorDeatils.class)
					.buildSessionFactory();
			
			//2. Get Session
			Session session = factory.openSession();
			
			//3.Begin a Transaction
			
			session.beginTransaction();
		/*	
			InstructorDeatils instructorDeatils = new InstructorDeatils("Dancing","danceyt.com");
			
			Instructor instructor= new Instructor("Siya","Jaju","siy@gmai.com",instructorDeatils);
			
			session.persist(instructor);
			
			session.persist(instructorDeatils);
		*/
			
			Instructor instructor=session.get(Instructor.class, 2);
			System.out.println(instructor);
			
			
			//4. Commit Transaction
			
			session.getTransaction().commit();
			
			// 5. Close session
			
			session.close();
			
			//6. FCATORY CLOSE
			factory.close();
		}
}
