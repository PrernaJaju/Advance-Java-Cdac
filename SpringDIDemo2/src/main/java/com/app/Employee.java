package com.app;

public class Employee {
	private int id;
	private String name;
	private double sal;
	private Date theDate;
	
	public Employee() {
		
	}

	public Employee(int id, String name, double sal, Date theDate) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.theDate = theDate;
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

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public Date getTheDate() {
		return theDate;
	}

	public void setTheDate(Date theDate) {
		this.theDate = theDate;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + ", theDate=" + theDate + "]";
	}
	

}
