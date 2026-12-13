package com.EmpManagement;

public class EmployeeServiceImpl implements EmployeeService{
	Employee[] employees = new Employee[100];
	int count=0;
	

	@Override
	public void addEmployee(Employee employee) {
		if(count<employees.length) {
			employees[count]=employee;
			count++;
			System.out.println("employee added succesfully!!");
		}else {
			System.out.println("Sorry,employee storage is full!!");
		}
		
	}

	@Override
	public void updateEmployee(int empid, String EmpName, String gender, String dept, double salary, int experience) {
		System.out.println("Request for updating emploee!!");
		for(int i=0;i<count;i++) {
			if(empid==employees[i].getEmpId()) {
				Employee employee = employees[i];
				employee.setEmpName(EmpName);
				employee.setDept(dept);
				employee.setGender(gender);
				employee.setSalary(salary);
				employee.setExperience(experience);
				System.out.println("employee information updated succesfully!!");
			}
		}
		
	}

	@Override
	public void deleteEmployee(int empid) {
		System.out.println("Request for deleting employee...");
		for(int i=0;i<count;i++) {
			if(empid==employees[i].getEmpId()) {
				for(int j=i;j<count-1;j++) {
					employees[j]=employees[j+1];
				}
				employees[count-1]=null;
				count--;
				return;
			}
		}
		
	}

	@Override
	public void findEmpbyId(int empid) {
		System.out.println("request for finding employee by id..");
		boolean flag=false;
		for(int i=0;i<count;i++) {
			if(empid==employees[i].getEmpId()) {
				employees[i].displayEmp();
				flag=true;
				return;
			}
		}
		if(!flag) {
			System.out.println("employee not found!!");
		}
		
	}

	@Override
	public void findAllEmployees() {
		System.out.println("request for displaying all employees..");
		for(int i=0;i<count;i++) {
			Employee employee = employees[i];
			employee.displayEmp();
			
		}
		
	}

}
