package com.service;
import java.util.ArrayList;

import com.dao.Employeedao;
import com.entity.Employee;
import com.exception.EmployeeNotFoundException;

public class EmployeeService {
	
	Employeedao dao = new Employeedao();
	
	public String  insertEmp(Employee employee) {
		
		String msg = dao.insertEmployee(employee);
		
		return msg;
		
	}
	
	public ArrayList<Employee> getAllEmp() {
		ArrayList<Employee> employees = dao.getAllEmp();
		
		return employees;
	}
	
	public Employee getEmpByName(String name) {
		
		Employee employee = dao.getEmpByName(name);
		
		if (employee != null) {
			return employee;
		}
		else {
			throw new EmployeeNotFoundException("Employee not found with name: "+ name);
		}


	}
	
	public String updateEmployee(Employee employee) {
		String msg = dao.updateEmployee(employee);
		
		return msg;
		
		
	}
	
	public Employee getEmpByID(int id) {
		Employee employee = dao.getEmpByID(id);
		
		if (employee != null) {
			return employee;
		}
		else {
			throw new EmployeeNotFoundException ("Employee not found with id: "+ id);
		}
	}
	
	public Employee getEmpByDep(String dep) {
		Employee employee = dao.getEmpByDep(dep);
		
		if (employee != null) {
			return employee;
		}
		else {
			throw new EmployeeNotFoundException("Employee not found with dep : "+ dep);
		}
	}
	
	public Employee getEmpBySalary(double salary) {
		Employee employee = dao.getEmpBySalary(salary);
		
		if (employee != null) {
			return employee;
		}
		else {
			throw new EmployeeNotFoundException("Employee not found with Salary:"+salary);
		}
	}
	
	public String deleteEmp(int id) {
		String deleteEmployee = dao.deleteEmployee(id);
		return deleteEmployee;
	}

}
