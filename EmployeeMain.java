package com.codegnan.abstactClass;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee e1 = new FulltimeEmployee("Ravi", 30000);
		Employee e2 = new PartTimeEmployee("Kiran", 500, 40);
		Employee e3 = new ContractEmployee("John", 55000);
		Employee[] employees = {e1, e2, e3};
		for(Employee emp: employees) {
			emp.display();
			System.out.println("Salary: "+emp.calculateSalary());
			System.out.println("----------------------------------");
		}
	}

}
