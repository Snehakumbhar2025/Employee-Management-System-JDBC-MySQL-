package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.EmployeeController;
import com.entity.Employee;
import com.exception.EmployeeNotFoundException;

public class Main {
	
	public static void main(String[] args) {
		
		

		EmployeeController controller = new EmployeeController();
		int choice=0;
		do {
		Scanner sc = new Scanner(System.in);
		System.out.println("======================================");
		System.out.println("1.Add Employee");
		System.out.println("2.Get By Employee name");
		System.out.println("3.Get All employees");
		System.out.println("4.Update Employee");
		System.out.println("5.Get By Employee ID ");
		System.out.println("6.Get By Employee Department");
		System.out.println("7.Get By Employee Salary ");
		System.out.println("8.Delete Employee by using  ID");
		System.out.println("9.Exit");
		
		System.out.println("--------------------------------------------------");
		
		System.out.println("Enter your Choice");
		
		choice = sc.nextInt();
		
		switch(choice) {
		
		case 1:
			System.out.println("Enter ID: ");
			int id= sc.nextInt();
			System.out.println("Enter name: ");
			String name = sc.next();
			System.out.println("Enter dep:");
			String dep = sc.next();
			System.out.println("Enter Salary:");
			Double salary = sc.nextDouble();
			
			Employee employee = new Employee(id,name,dep,salary);
		    String msg = controller.insertEmp(employee);
		    System.out.println(msg);
		    break;
		    
		case 2: 
			System.out.println("Enter name to Get Employee");
			String empname= sc.next();
			
			try {
			Employee emp = controller.getEmpByName(empname);
			System.out.println("ID : "+emp.getId());
			System.out.println("Name :"+emp.getName());
			System.out.println("Department:"+emp.getDep());
			System.out.println("Salary:"+emp.getSalary());
			}catch(EmployeeNotFoundException e) {
				System.out.println(e.getMessage());
			}
		    break;
		    
		case 3:
			ArrayList<Employee> emp2 = controller.getAllEmp();
			
			for (Employee e : emp2) {
				
				System.out.println("ID : "+e.getId());
				System.out.println("Name :"+e.getName());
				System.out.println("Department:"+e.getDep());
				System.out.println("Salary:"+e.getSalary());
				
				System.out.println("==========================");
				
			}
		    break;
		    
		case 4:
			System.out.println("Enter ID: ");
			int id1= sc.nextInt();
			System.out.println("Enter name: ");
			String name1 = sc.next();
			System.out.println("Enter dep:");
			String dep1 = sc.next();
			System.out.println("Enter Salary:");
			Double salary1 = sc.nextDouble();
			
			Employee employee1 = new Employee(id1,name1,dep1,salary1);
		    
			String msg1 = controller.updateEmployee(employee1);
		    System.out.println(msg1);
		    
		case 5:
			System.out.println("Enter ID of employee");
			int id11 = sc.nextInt();
			
			try {
			Employee employee2 = controller.getEmpByID(id11);
			System.out.println("ID : "+employee2.getId());
			System.out.println("Name :"+employee2.getName());
			System.out.println("Department:"+employee2.getDep());
			System.out.println("Salary:"+employee2.getSalary());
			}catch(Exception e) {
				System.out.println(e.getMessage());
			}
			break;
			
		case 6:
			System.out.println("Enter Department of Employee");
			String dep11 = sc.next();
			
			try {
			Employee employee2 = controller.getEmpByDep(dep11);
			System.out.println("ID : "+employee2.getId());
			System.out.println("Name :"+employee2.getName());
			System.out.println("Department:"+employee2.getDep());
			System.out.println("Salary:"+employee2.getSalary());
			}catch (Exception e) {
				System.out.println(e.getMessage());
			}
			break;
			
		case 7 :
			System.out.println("Enter Salary of Employee");
			double salary11 = sc.nextDouble();
			
			try {
			Employee employee2 = controller.getEmpBySalary(salary11);
			System.out.println("ID : "+employee2.getId());
			System.out.println("Name :"+employee2.getName());
			System.out.println("Department:"+employee2.getDep());
			System.out.println("Salary:"+employee2.getSalary());
			}catch (Exception e) {
				System.out.println(e.getMessage());
			}
			break;
			
		case 8:
			System.out.println("Enter ID to delete Employee");
			int id111 = sc.nextInt();
			
			String message = controller.deleteEmp(id111);
			System.out.println(message);
			break;
			
		    
		case 9:
			System.out.println("Thank you");
			break;
		default : 
			System.out.println("Invalid Choice");
		
		
		
		}
		
		
		}while(choice !=9);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

		
		

		
		
	}

}
