package com.tcs.jdbc_servlet_prepared_statement_curd_operation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

import com.tcs.jdbc_servlet_prepared_statement_curd_operation.connection.JdbcEmployeeConnection;
import com.tcs.jdbc_servlet_prepared_statement_curd_operation.dto.Employee;
 
public class EmployeeDeo {
		 static Connection connection=JdbcEmployeeConnection.createJdbcemployeeConnection();
		/*
		 *saveEmployeeDeo(Employee employee) method
		 *
		 * @return Employee
		 */
		public Employee saveEmployeeDeo(Employee employee) {
//			
			
			String insertSqlQuery="insert into employee(id,name,email,password,phone,dob,doj) values (?,?,?,?,?,?,?)";
			
			
			try {
				PreparedStatement ps= connection.prepareStatement(insertSqlQuery);
				ps.setInt(1, employee.getId());
				ps.setString(2, employee.getName());
				ps.setString(3, employee.getEmail());
				ps.setString(4, employee.getPassword());
				ps.setLong(5, employee.getPhone());
				ps.setObject(6, employee.getDob());
				ps.setObject(7, employee.getDoj());
				
				
				int a=ps.executeUpdate();
				
				return a!=0?employee:null;
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
			
		}
		/*
		 * deleteEmployeeByIdQuery(int) method
		 * @return boolean
		 */
		public boolean deleteEmployeeByIdQuery(int employeeId) {
			String deleteQuery="DELETE FROM employee WHERE id = ?";
			try {
				PreparedStatement ps=connection.prepareStatement(deleteQuery);
				ps.setInt(1, employeeId);
				
				int a =ps.executeUpdate();
				return a!=0?true:false;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
			}
		}
		
		/*
		 * updateEmployeeByIdQuery(String,int) method
		 * @return boolean
		 */
		public boolean updateEmployeeByIdQuery(String name ,int id) {
			String updateQuery="update employee set name=? where id=?";
			try {
				PreparedStatement ps=connection.prepareStatement(updateQuery);
				ps.setString(1, name);
				ps.setInt(2, id);
				int a=ps.executeUpdate();
				return a!=0?true:false;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
			}
			
			
		}
		public Employee getEmployeeByIdQuery(int employeeId) {
			String getQuery="select * from employee where id = ?";
			try {
				PreparedStatement ps =connection.prepareStatement(getQuery);
				ps.setInt(1, employeeId);
				ResultSet res=ps.executeQuery();
				if(res.next()) {
					int id =res.getInt("id");
					String name=res.getString("name");
					String email=res.getString("email");
					
					String password=res.getString("password");
					long phone=res.getLong("phone");
					LocalDate dob=res.getDate("dob").toLocalDate();
					LocalDate doj=res.getDate("doj").toLocalDate();
					
					
					Employee employee=new Employee();
					employee.setId(id);
					employee.setName(name);
					employee.setEmail(email);
					employee.setPassword(password);
					employee.setPhone(phone);
					employee.setDob(dob);
					employee.setDoj(doj);
					return employee;
				}
				else
				{
					System.out.println("Something went Wrong in EmployeeDeo..");
					return null;
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
			
		}
		
		/*
		 * DisplayEmployeeByQuery(String,int) method
		 * @return List<Employee>
		 */
		public static List<Employee>  displayEmployeeByQuery() {
			String displayQuery="select * from employee";
			List<Employee> list= new LinkedList<Employee>();
			try {
				PreparedStatement ps =connection.prepareStatement(displayQuery);
				ResultSet res=ps.executeQuery();
				while(res.next()) {
					Employee employee=new Employee();
					employee.setId(res.getInt("id"));
					employee.setName(res.getString("name"));
					employee.setEmail(res.getString("email"));
					employee.setPassword(res.getString("password"));
					employee.setPhone(res.getLong("phone"));
					employee.setDob(res.getDate("dob").toLocalDate());
					employee.setDoj(res.getDate("doj").toLocalDate());
					
					list.add(employee);
				}
				return list;
						
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}	
		}
		
		
		
		
}	
