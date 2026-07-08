package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.app.entity.Student;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//1. Get Session Factory
		
		SessionFactory factory = 
				new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Student.class)
				.buildSessionFactory();
		
		//2. Get Session
		Session session = factory.openSession();
		
		//3.Begin a Transaction
		
		session.beginTransaction();
		
		//a. Persist Student 
	/*	
		Student s = new Student();
		s.setFirstName("Siya");
		s.setLastName("Jaju");
		s.setEmail("siya@gmail.com");
		
		//session.save(s);
		session.persist(s);
	*/
		
		// B. get student by id 
	/*	System.out.println("Enter id:");
		int id = sc.nextInt();
		Student student = session.get(Student.class, id);
		System.out.println(student);
		*/
		//C . Update Student
		
//		System.out.println("Enter id:");
//		int id = sc.nextInt();
//		Student student = session.get(Student.class, id);
//		student.setLastName("Bhattad");
//		session.merge(student);
	 
		
		//d delete 
	/*	System.out.println("Enter id:");
		int id = sc.nextInt();
		Student student = session.get(Student.class, id);
	    session.remove(student);
	*/	
		// HQL
		
	/*	
		Query <Student> query=session.createQuery(" from Student");
		List<Student> list = query.list();
		
		list.forEach(x-> System.out.println(x));
		System.out.println("=================================");
		List<Student> list1 = session.createQuery("FROM Student").list();
		
		list1.forEach(x-> System.out.println(x));
		
		*/
		
		Query <Student> query=session.createQuery(" from Student where lastName=:name");
		query.setParameter("name", "Bhattad");
		List<Student> list = query.list();	
		list.forEach(x-> System.out.println(x));
		
		
		
		
		//4. Commit Transaction
		
		session.getTransaction().commit();
		
		// 5. Close session
		
		session.close();
		
		//6. FCATORY CLOSE
		factory.close();
		
	}
}
