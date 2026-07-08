package com.app;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.app.entity.Employee;

import jakarta.persistence.TypedQuery;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//1. Get Session Factory
		
		SessionFactory factory = 
				new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory();
		
		//2. Get Session
		Session session = factory.openSession();
		
		//3.Begin a Transaction
		session.beginTransaction();
		
//		Employee e = new Employee("Prerna",190000,"Sde");
//		Employee e1 = new Employee("Yash",90000,"Sde1");
//		Employee e2= new Employee("Siya",210000,"HR");
//		Employee e3 = new Employee("Shivam",890000,"CEO");
//
//		session.persist(e);
//		session.persist(e1);
//		session.persist(e2);
//		session.persist(e3);
//		
//		System.out.println("saved!");
		
		
		TypedQuery<Employee> que=session.getNamedQuery("findEmpByName");
		que.setParameter("name", "siya");
		List<Employee> emp= que.getResultList();
		emp.forEach(x-> System.out.println(x));
		
		System.out.println("done ");
		
		
		session.createNamedQuery("findEmpByName", Employee.class)
		.setParameter("name","shivam").list().forEach(System.out::println);
		
		System.out.println("get sum of sal:");
		Query query = session.createQuery("select sum(salary) from Employee");
		System.out.println(query);
		
		System.out.println("get max from sal");
		Query query1 = session.createQuery("select max(salary) from Employee");		

		
		// 5. Close session
		
		session.close();
		
		//6. FCATORY CLOSE
		factory.close();
		
	}
}
