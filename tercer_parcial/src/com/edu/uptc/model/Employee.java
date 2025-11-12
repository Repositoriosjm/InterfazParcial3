package com.edu.uptc.model;

public class Employee {
	
	private String nameEmployee;
	private String password;
	public Employee(String nameEmployee, String password) {
		super();
		this.nameEmployee = nameEmployee;
		this.password = password;
	}
	public String getNameEmployee() {
		return nameEmployee;
	}
	public void setNameEmployee(String nameEmployee) {
		this.nameEmployee = nameEmployee;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "Employee [nameEmployee=" + nameEmployee + ", password=" + password + "]";
	}
	
	

}
