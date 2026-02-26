package com.tcs.jdbc_servlet_prepared_statement_curd_operation.controller;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.tcs.jdbc_servlet_prepared_statement_curd_operation.dao.EmployeeDeo;
import com.tcs.jdbc_servlet_prepared_statement_curd_operation.dto.Employee;

public class UpdateEmployeeNameByIdController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		displayEmployee();
	}
	static EmployeeDeo deo=new EmployeeDeo();
	public static void updateEmploye() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Employe Id to Update Name: ");
		int id =scanner.nextInt();
		System.out.println("Enter Employee name for Update: ");
		String name=scanner.next();
		
		boolean b=deo.updateEmployeeByIdQuery(name, id);
		String msg=b?"Updated":"Something Went Wrong";
		System.out.println(msg);
		if(b) {
			Employee employee=deo.getEmployeeByIdQuery(id);
			
			
			System.out.println(employee);
		}
	}
	public static void displayEmployee() {
		List<Employee> list=deo.displayEmployeeByQuery();
		 for(Employee emp:list) {
			 System.out.println(emp);
		 }
	}

}
