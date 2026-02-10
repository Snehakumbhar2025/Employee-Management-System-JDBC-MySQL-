package com.controller;

import java.util.ArrayList;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {
	
	EmployeeService service = new EmployeeService();
	 
	public String  insertEmp (Employee employee) {
		
		String msg = service.insertEmp(employee); 
		
		return msg;
	}
	
	public ArrayList<Employee> getAllEmp() {
		ArrayList<Employee> employees = service.getAllEmp();
		
		return employees;
	}
	
	public Employee getEmpByName(String name) {
		Employee employee = service.getEmpByName(name); 
		return employee;
	}
	
	public String updateEmployee(Employee employee) {
		String msg = service.updateEmployee(employee);
		return msg;
	}
	
	public Employee getEmpByID(int id) {
		Employee employee = service.getEmpByID(id);
		return employee;
	}
    
	public Employee getEmpByDep(String dep) {
		Employee employee = service.getEmpByDep(dep);
		return employee;
	}
	
	public Employee getEmpBySalary(double salary) {
		Employee employee = service.getEmpBySalary(salary); 
		return employee;
	}
	
	public String deleteEmp(int id) {
		String deleteEmp = service.deleteEmp(id);
		return deleteEmp;
		
	}
	
}
