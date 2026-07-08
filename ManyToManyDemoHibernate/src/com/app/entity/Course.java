package com.app.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Course {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="titel")
	private String titel;
   @ManyToMany(cascade = CascadeType.PERSIST,fetch = FetchType.EAGER)
	
	@JoinTable(name="stud_cour", joinColumns=@JoinColumn(name="courId"),
			inverseJoinColumns = @JoinColumn(name="studId"))
	
	private Set<Student> students;
   
   public Course() {
	   
   }

public Course(String titel) {
	super();
	this.titel = titel;
}

public String getTitel() {
	return titel;
}

public void setTitel(String titel) {
	this.titel = titel;
}

public Set<Student> getStudents() {
	return students;
}

public void setStudents(Set<Student> students) {
	this.students = students;
}

@Override
public String toString() {
	return "Course [id=" + id + ", titel=" + titel + "]";
}

   public void add(Student tempStud) {
	   if(students==null) {
		   students = new HashSet<Student>();  
	   }
	  students.add(tempStud); 
   }
}
