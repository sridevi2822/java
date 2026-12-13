package com.EmpManagement;

public interface EmployeeService {
	void addEmployee(Employee employee);
	void updateEmployee(int empid,String EmpName,String gender,String dept,double salary,int experience);
	void deleteEmployee(int empid);
	void findEmpbyId(int empid);
	void findAllEmployees();
}
