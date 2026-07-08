package com.app.bean;

import java.io.Serializable;

public class Employee implements Serializable {
	private String firstName;
	private String lastName;
	private String age;
	
	public Employee() {
		
	}

		public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	
	
}
