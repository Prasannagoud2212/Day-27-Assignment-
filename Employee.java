package com.codegnan.abstactClass;
public abstract class Employee {
	String name;
	Employee(String name){
		this.name=name;
	}
	
	//abstract methods
	abstract double calculateSalary();
	
	void display() {
		System.out.println("Employee Name: "+name);
	}

}
