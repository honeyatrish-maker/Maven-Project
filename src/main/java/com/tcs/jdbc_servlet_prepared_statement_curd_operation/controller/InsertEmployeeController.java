package com.tcs.jdbc_servlet_prepared_statement_curd_operation.controller;

import java.time.LocalDate;

import com.tcs.jdbc_servlet_prepared_statement_curd_operation.dao.EmployeeDeo;
import com.tcs.jdbc_servlet_prepared_statement_curd_operation.dto.Employee;

public class InsertEmployeeController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDeo deo=new EmployeeDeo();
		
		
		Employee employee=new Employee();
		employee.setId(1012);
		employee.setName("Hari");
		employee.setEmail("hari@gmail.com");
		employee.setPassword("Hari@123");
		employee.setPhone(452156989);
		employee.setDob(LocalDate.parse("2002-11-30"));
		employee.setDoj(LocalDate.parse("2026-02-28"));
		
		Employee employee2=deo.saveEmployeeDeo(employee);
		String msg=employee2!=null?"Data Stored":"Something Went wrong";
		System.out.println(msg);
	}

}
