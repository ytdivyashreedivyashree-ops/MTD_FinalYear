package com.instance;

class Employee {

	String name;
	int salary;

	void showSalary() {
		System.out.println("Employee Name: " + name);
		System.out.println("Salary: " + salary);
	}
}

public class UseEmployee {

	public static void main(String[] args) {

		Employee e = new Employee();
		e.name = "Ravi";
		e.salary = 30000;

		e.showSalary();
	}
}
