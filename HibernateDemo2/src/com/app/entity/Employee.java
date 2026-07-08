package com.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;


@NamedQueries({
	@NamedQuery(name="findEmpByName",
	query="from Employee e where e.name=:name")
})
@Entity
@Table
public class Employee {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id;
	String name;
	int salary;
	String job;
	public Employee() {
		
	}
	public Employee( String name, int salary, String job) {
		super();
		this.name = name;
		this.salary = salary;
		this.job = job;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getJob() {
		return job;
	}
	public void setJob(String job) {
		this.job = job;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", job=" + job + "]";
	}
	
	

}
