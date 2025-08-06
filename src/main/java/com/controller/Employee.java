package com.controller;

public class Employee {
	private String name;
	private int age;
	private String role;
	private int salary;
	private String isMale;
	public Employee(String name, int age, String role, int salary, String isMale) {
		super();
		this.name = name;
		this.age = age;
		this.role = role;
		this.salary = salary;
		this.isMale = isMale;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", role=" + role + ", salary=" + salary + ", isMale="
				+ isMale + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getIsMale() {
		return isMale;
	}
	public void setIsMale(String isMale) {
		this.isMale = isMale;
	}

}

