package com.EmpManagement;

import java.util.Scanner;

public class EmployeeManagement {

	public static void main(String[] args) {
		System.out.println("lets begin!!");
		Scanner sc=new Scanner(System.in);
		EmployeeService Employeeservice= new EmployeeServiceImpl();
		boolean flag=true;
		while(flag) {
			System.out.println("1.Employee creation");
			System.out.println("2.update employee");
			System.out.println("3.Delete employee");
			System.out.println("4.find employee by ID");
			System.out.println("5.Display all employees");
			System.out.println("6.EXIT");
			System.out.println("choose any service btw(1-6)");
			
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1: {
				System.out.println("enter employee id");
				int empid=sc.nextInt();
				
				System.out.println("enter employee name");
				String empname=sc.next();
				
				System.out.println("enter gender");
				String gender=sc.next();
				
				System.out.println("enter department name: ");
				String deptname=sc.next();
				
				System.out.println("enter employee salary");
				double sal=sc.nextDouble();
				
				System.out.println("enter employee experience");
				int exp=sc.nextInt();
				
				Employee employee=new Employee(empid,empname,gender,deptname,sal,exp);
				
				Employeeservice.addEmployee(employee);
				break;
			}
			
			case 2: {
				System.out.println("enter employee id");
				int empid=sc.nextInt();
				
				System.out.println("enter employee name");
				String empname=sc.nextLine();
				
				System.out.println("enter gender");
				String gender=sc.next();
				
				System.out.println("enter department name: ");
				String deptname=sc.next();
				
				System.out.println("enter employee salary");
				double sal=sc.nextDouble();
				
				System.out.println("enter employee experience");
				int exp=sc.nextInt();
				
				Employeeservice.updateEmployee(empid, empname, gender, deptname, sal, exp);
				break;
				
			}
			
			case 3: {
				System.out.println("enter employee id");
				int empid=sc.nextInt();
				
				Employeeservice.deleteEmployee(empid);
				break;
			}
			
			case 4: {
				System.out.println("enter employee id");
				int empid=sc.nextInt();
				
				Employeeservice.findEmpbyId(empid);
				break;
				
			}
			
			case 5:{
				Employeeservice.findAllEmployees();
				break;
			}
			
			case 6:{
				System.out.println("Thankyou for visiting employee management!!");
				flag=false;
				break;
			}
			default:
				System.out.println("Invalid choice,choose again.");
				break;
			
			}
		}

	}

}
