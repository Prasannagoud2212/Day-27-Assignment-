package com.codegnan.abstactClass;

public class FulltimeEmployee extends Employee{

	double monthlySalary;

	public FulltimeEmployee(String name, double monthlySalary) {
		super(name);
		this.monthlySalary = monthlySalary;
	}

	@Override
	double calculateSalary() {
		// TODO Auto-generated method stub
		return monthlySalary;
	}
	
	

}
