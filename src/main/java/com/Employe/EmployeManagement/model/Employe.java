package com.Employe.EmployeManagement.model;

import com.Employe.EmployeManagement.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Employe {
	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY)
	private int id;
	private String name;
	@Column(unique=true)
	private String email;
	private String department;
	 @Enumerated(EnumType.STRING)
	    private Status status;
	private double salary;
   public Employe() {
	   
   }
   public int getId() {
	return id;
   }
  
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public String getDepartment() {
	return department;
   }
   public void setDepartment(String department) {
	this.department = department;
   }
   public double getSalary() {
	return salary;
   }
   public void setSalary(double salary) {
	this.salary = salary;
   }
   public Status getStatus() {
	   return status;
   }
   public void setStatus(Status status) {
       this.status = status;
   }
   @Override
   public String toString() {
	return "Employe [id=" + id + ", name=" + name + ", email=" + email + ", department=" + department + ", salary="
			+ salary + "]";
   }
   public Employe(String name, String email, String department, double salary) {
	super();
	this.name = name;
	this.email = email;
	this.department = department;
	this.salary = salary;
   }
  

  
}
