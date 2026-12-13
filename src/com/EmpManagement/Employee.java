package com.EmpManagement;

public class Employee {
	private int EmpId;
	private String EmpName;
	private String gender;
	private String dept;
	private double salary;
	private int experience;
	
	
	public void displayEmp() {
		System.out.println("Employee[EmpId=" +EmpId +", EmpName=" + EmpName + ",gender=" +gender + ", dept= "+dept +
				", salary= "+salary+ ", experience= " +experience + "]");
	}
	
	
	public Employee(int empId, String empName, String gender, String dept, double salary, int experience) {
		super();
		EmpId = empId;
		EmpName = empName;
		this.gender = gender;
		this.dept = dept;
		this.salary = salary;
		this.experience = experience;
	}
	public int getEmpId() {
		return EmpId;
	}
	public void setEmpId(int empId) {
		EmpId = empId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	
}
