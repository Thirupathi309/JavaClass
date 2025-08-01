package com.java.constructors;

public class Employee {
	String name;
	float salary;
	public Employee(String name, float salary) {
		super();
		this.name = name;
		this.salary = salary;
		System.out.println(this.name+"---"+this.salary);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Raju", 50000.00f);
	}
}
