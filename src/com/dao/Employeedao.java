package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.entity.Employee;
import com.util.JdbcConnection;

public class Employeedao {
	
	static Connection con =  JdbcConnection.createConnection();

	
	// Recommended 
	public String  insertEmployee(Employee employee) {
		
		try {
        //by using preparedstatement we can pass Query Parameter			
		PreparedStatement pst =con.prepareStatement("insert into employees values(?,?,?,?)");
		pst.setInt(1, employee.getId());
		pst.setString(2, employee.getName());
		pst.setString(3, employee.getDep());
		pst.setDouble(4, employee.getSalary());
		
		pst.execute();
		
	
		}catch (Exception e) {
			
			System.out.println(e.getMessage());
		}
		
		return "Employee Insertion success";
		
	}
	
	
	public  ArrayList <Employee> getAllEmp() {
		
		ArrayList <Employee> employees = new ArrayList<Employee>();
		try {
		PreparedStatement statement = con.prepareStatement("select *from employees");
		ResultSet rs = statement.executeQuery();
		
		while (rs.next()) { // Data is there in DB - return true
			
			int id = rs.getInt("id");
			String name  = rs.getString("name");
			String dep = rs.getString("dep");
			double salary=rs.getDouble("salary");
			
			Employee employee = new Employee(id , name , dep , salary);
			employees.add(employee);
		}
		
		
		}catch (Exception e ) {
			System.out.println(e.getMessage());
		}
		
		return employees;
		
	}
	
	public Employee getEmpByName(String empname) {
		
		Employee employee=null;
		try {
		PreparedStatement pst = con.prepareStatement("select *from employees where name=?");
		pst.setString(1, empname);
		
		ResultSet rs = pst.executeQuery();
		
		while(rs.next()) {  // it is must to check 
		int id =rs.getInt("id");
		String name = rs.getString("name");
		String  dep = rs.getString("dep");
		Double salary = rs.getDouble("salary");
		
		employee = new Employee(id,name, dep , salary);
		}
		
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return employee;
	}
	
	
	public String updateEmployee(Employee employee) {
		
		try {
		PreparedStatement pst = con.prepareStatement("update employees set name=? , dep=? , salary=? where id=?  ");
		pst.setString(1, employee.getName());
		pst.setString(2, employee.getDep());
		pst.setDouble(3, employee.getSalary());
		pst.setInt(4, employee.getId());
		
		pst.execute(); // use for delete , update , insert
		
		
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return "Employee data updated";
	}
	
	
	public Employee getEmpByID(int id) {
		
		Employee employee = null;
		try { 
		PreparedStatement pst = con.prepareStatement("select *from employees where id = ?");
		pst.setInt(1, id);
		
		ResultSet rs = pst.executeQuery();
		
		while (rs.next()) {
			int id1 =rs.getInt("id");
			String name = rs.getString("name");
			String dep = rs.getString("dep");
			Double salary=rs.getDouble("salary");
			
			employee = new Employee(id1,name,dep,salary);
		}
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return employee;
		
		
	}
	
	public Employee getEmpByDep(String dep) {
		Employee employee = null;
		try {
		PreparedStatement pst = con.prepareStatement("select *from employees where dep = ?");
		pst.setString(1,dep);
		
		ResultSet rs = pst.executeQuery();
		while (rs.next()) {
		int id =rs.getInt("id");
		String name = rs.getString("name");
		String dep1 = rs.getString("dep");
		double salary = rs.getDouble("salary");
		
		employee = new Employee(id , name , dep1 , salary);}
		
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return employee;
		
		
	}
	
	public Employee getEmpBySalary(double salary) {
		Employee employee = null;
		try {
		PreparedStatement pst = con.prepareStatement("select *from employees where salary = ?");
		pst.setDouble(1, salary);
		
		ResultSet rs = pst.executeQuery();
		
		while (rs.next()) {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			String dep = rs.getString("dep");
			double salary1 = rs.getDouble("salary");
			
			employee = new Employee(id , name , dep , salary1);
			}
		
		
		}catch (Exception e ) {
			System.out.println(e.getMessage());
		}
		
		return employee;
	}
	
	public String deleteEmployee(int id) {
		try {
		PreparedStatement pst = con.prepareStatement("delete from employees where id=?");
		pst.setInt(1, id);
		pst.execute();
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return "Employee deleted!";
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
